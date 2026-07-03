#!/usr/bin/env python3
import struct
import gzip
import os

OUT_DIR = "src/main/resources/data/savanna_update/structure/nomadic"
os.makedirs(OUT_DIR, exist_ok=True)
OUT_FILE = os.path.join(OUT_DIR, "tent.nbt")

def tag_header(tag_type, name):
    return struct.pack("B", tag_type) + struct.pack(">H", len(name)) + name.encode("utf-8")
def write_byte(name, value):
    return tag_header(1, name) + struct.pack("b", value)
def write_short(name, value):
    return tag_header(2, name) + struct.pack(">h", value)
def write_int(name, value):
    return tag_header(3, name) + struct.pack(">i", value)
def write_string(name, value):
    encoded = value.encode("utf-8")
    return tag_header(8, name) + struct.pack(">H", len(encoded)) + encoded
def write_int_array(name, values):
    data = struct.pack(">i", len(values)) + b"".join(struct.pack(">i", v) for v in values)
    return tag_header(11, name) + data
def write_int_list(name, values):
    data = struct.pack("B", 3) + struct.pack(">i", len(values)) + b"".join(struct.pack(">i", v) for v in values)
    return tag_header(9, name) + data
def write_list(name, item_type, items):
    data = struct.pack("B", item_type) + struct.pack(">i", len(items)) + b"".join(items)
    return tag_header(9, name) + data
def unnamed_compound(content):
    return content + struct.pack("B", 0)
def named_compound(name, content):
    return tag_header(10, name) + content + struct.pack("B", 0)

def palette_entry(name, properties=None):
    parts = [write_string("Name", name)]
    if properties:
        props = b"".join(write_string(k, v) for k, v in properties.items())
        parts.append(named_compound("Properties", props))
    return b"".join(parts)

palette_map = {
    ' ': palette_entry("minecraft:air"),
    'P': palette_entry("minecraft:acacia_planks"),
    'Y': palette_entry("minecraft:yellow_terracotta"),
    'O': palette_entry("minecraft:orange_terracotta"),
    'C': palette_entry("minecraft:red_carpet"),
    'F': palette_entry("minecraft:campfire", {"facing": "north", "lit": "true", "signal_fire": "false", "waterlogged": "false"}),
    'W': palette_entry("minecraft:yellow_wool"),
    'w': palette_entry("minecraft:orange_wool"),
    'B': palette_entry("minecraft:hay_block", {"axis": "y"}),
    'L': palette_entry("minecraft:lantern", {"hanging": "false", "waterlogged": "false"}),
}

palette = [palette_map[' ']]
char_to_id = {' ': 0}
for char, entry in palette_map.items():
    if char != ' ':
        palette.append(entry)
        char_to_id[char] = len(palette) - 1

layers = [
    # y=0: Floor
    [
        "   PPPPP   ",
        "  PPPPPPP  ",
        " PPPPPPPPP ",
        "PPPPPPPPPPP",
        "PPPPPPPPPPP",
        "PPPPPPPPPPP",
        "PPPPPPPPPPP",
        "PPPPPPPPPPP",
        " PPPPPPPPP ",
        "  PPPPPPP  ",
        "   PPPPP   ",
    ],
    # y=1: Walls and interior
    [
        "   YYOYY   ",
        "  YY   YY  ",
        " YYB   BYY ",
        "YY  CCC  YY",
        "O  CCCCC  O",
        "Y  CCFCC  Y",
        "O  CCCCC  O",
        "YY  CCC  YY",
        " YY     YY ",
        "  YY   YY  ",
        "   Y   Y   ",
    ],
    # y=2: Walls
    [
        "   YYOYY   ",
        "  YY   YY  ",
        " YY     YY ",
        "YY       YY",
        "O         O",
        "Y         Y",
        "O         O",
        "YY       YY",
        " YY     YY ",
        "  YY   YY  ",
        "   Y   Y   ",
    ],
    # y=3: Walls top
    [
        "   YYYYY   ",
        "  YY   YY  ",
        " YY     YY ",
        "YY       YY",
        "Y         Y",
        "Y         Y",
        "Y         Y",
        "YY       YY",
        " YY     YY ",
        "  YY   YY  ",
        "   Y   Y   ",
    ],
    # y=4: Roof tier 1
    [
        "   WWWWW   ",
        "  WWwwwWW  ",
        " WWw   wWW ",
        "WWw     wWW",
        "Ww       wW",
        "Ww       wW",
        "Ww       wW",
        "WWw     wWW",
        " WWw   wWW ",
        "  WWwwwWW  ",
        "   WWWWW   ",
    ],
    # y=5: Roof tier 2
    [
        "           ",
        "    WWW    ",
        "   WWwWW   ",
        "  WWwwwWW  ",
        "  WwwwwwW  ",
        "  WwwwwwW  ",
        "  WwwwwwW  ",
        "  WWwwwWW  ",
        "   WWwWW   ",
        "    WWW    ",
        "           ",
    ],
    # y=6: Roof tier 3
    [
        "           ",
        "           ",
        "           ",
        "   WWWWW   ",
        "   WWwWW   ",
        "   WwwwW   ",
        "   WWwWW   ",
        "   WWWWW   ",
        "           ",
        "           ",
        "           ",
    ],
    # y=7: Roof tier 4 (smoke hole)
    [
        "           ",
        "           ",
        "           ",
        "           ",
        "    WWW    ",
        "   Ww wW   ",
        "    WWW    ",
        "           ",
        "           ",
        "           ",
        "           ",
    ]
]

WIDTH = 11
LENGTH = 13
HEIGHT = len(layers)

blocks = []
for y, layer in enumerate(layers):
    for z, row in enumerate(layer):
        if len(row) != WIDTH:
            print(f"ERROR: y={y} z={z} has length {len(row)}")
        for x, char in enumerate(row):
            state = char_to_id[char]
            if state != 0 or y == 0:
                blocks.append((x, y, z, state))

def block_compound(x, y, z, state):
    return unnamed_compound(write_int("state", state) + write_int_list("pos", [x, y, z]))

data_items = [block_compound(x, y, z, state) for x, y, z, state in blocks]
palette_items = [unnamed_compound(entry) for entry in palette]

def entity_compound(id_str, x, y, z, extra_tags=b""):
    nbt_inner = write_string("id", id_str) + extra_tags
    pos_tag = write_list("pos", 6, [struct.pack(">d", v) for v in (x, y, z)])
    block_pos_tag = write_int_list("blockPos", [int(x), int(y), int(z)])
    nbt_tag = named_compound("nbt", nbt_inner)
    return unnamed_compound(pos_tag + block_pos_tag + nbt_tag)

entities = [
    entity_compound("savanna_update:nomad", 5.5, 1.0, 11.5)
]

root_content = b"".join([
    write_int("DataVersion", 4325),
    write_int_list("size", [WIDTH, HEIGHT, LENGTH]),
    write_list("palette", 10, palette_items),
    write_list("blocks", 10, data_items),
    write_list("entities", 10, entities),
])

nbt_data = named_compound("", root_content)

with gzip.open(OUT_FILE, "wb") as f:
    f.write(nbt_data)

print(f"Generated {OUT_FILE}")
