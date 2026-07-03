#!/usr/bin/env python3
"""Generate simple placeholder textures for Savanna Update."""

import os
import random
from PIL import Image, ImageDraw

random.seed(42)

OUT_DIR = "src/main/resources/assets/savanna_update/textures"

def save(img, path):
    full = os.path.join(OUT_DIR, path)
    os.makedirs(os.path.dirname(full), exist_ok=True)
    img.save(full)
    print(f"Saved {full}")


def noise_layer(size, base, variations, alpha=255):
    img = Image.new("RGBA", size, base)
    draw = ImageDraw.Draw(img)
    for _ in range(size[0] * size[1] // 2):
        x = random.randint(0, size[0] - 1)
        y = random.randint(0, size[1] - 1)
        c = random.choice(variations)
        draw.point((x, y), c + (alpha,))
    return img


def wood_side(size=(16, 16), dark=(140, 80, 40), light=(170, 100, 50)):
    img = Image.new("RGBA", size, dark)
    draw = ImageDraw.Draw(img)
    for y in range(0, size[1], 4):
        draw.line([(0, y), (size[0], y)], fill=light + (255,), width=1)
    for _ in range(40):
        x = random.randint(0, size[0] - 1)
        y = random.randint(0, size[1] - 1)
        draw.point((x, y), (120, 70, 35, 255))
    return img


def wood_top(size=(16, 16), ring=(160, 95, 50), center=(200, 130, 80)):
    img = Image.new("RGBA", size, center)
    draw = ImageDraw.Draw(img)
    cx, cy = size[0] // 2, size[1] // 2
    for r in range(1, size[0] // 2, 2):
        draw.ellipse([cx - r, cy - r, cx + r, cy + r], outline=ring + (255,))
    for _ in range(30):
        x = random.randint(0, size[0] - 1)
        y = random.randint(0, size[1] - 1)
        draw.point((x, y), (140, 80, 45, 255))
    return img


def planks(size=(16, 16)):
    img = Image.new("RGBA", size, (185, 110, 60))
    draw = ImageDraw.Draw(img)
    for y in range(0, size[1], 4):
        draw.line([(0, y), (size[0], y)], fill=(165, 95, 50, 255), width=1)
    return img


def leaves(size=(16, 16)):
    img = noise_layer(size, (90, 120, 50), [(80, 110, 40), (100, 135, 55), (70, 100, 35)])
    return img


def sapling(size=(16, 16)):
    img = Image.new("RGBA", size, (0, 0, 0, 0))
    draw = ImageDraw.Draw(img)
    draw.line([(8, 14), (8, 10)], fill=(100, 70, 40, 255), width=1)
    draw.ellipse([5, 6, 11, 10], fill=(100, 140, 50, 255))
    draw.ellipse([6, 3, 10, 6], fill=(110, 150, 55, 255))
    return img


def entity_texture(name, base_color, size=(64, 64)):
    img = Image.new("RGBA", size, base_color)
    draw = ImageDraw.Draw(img)
    # Add some simple markings
    if name == "ostrich":
        # Darker wings/tail
        draw.rectangle([0, 40, 64, 64], fill=(160, 130, 90, 255))
        # Neck/head hint
        draw.rectangle([24, 0, 40, 30], fill=(200, 170, 120, 255))
    elif name == "antelope":
        # Lighter belly
        draw.rectangle([0, 48, 64, 64], fill=(210, 180, 140, 255))
        # Horns hint
        draw.rectangle([10, 0, 18, 20], fill=(80, 60, 40, 255))
        draw.rectangle([46, 0, 54, 20], fill=(80, 60, 40, 255))
    return img


def saddle_texture(size=(128, 64)):
    img = Image.new("RGBA", size, (0, 0, 0, 0))  # fully transparent base
    draw = ImageDraw.Draw(img)

    # UV layout for the ostrich body (W=7, H=8, D=12) with texOffs(0, 0):
    # down:   (12,  0)  7x12
    # up:     (19,  0)  7x12   <- saddle seat (back)
    # west:   ( 0, 12) 12x8   <- right side
    # north:  (12, 12)  7x8   <- front
    # east:   (19, 12) 12x8   <- left side
    # south:  (31, 12)  7x8   <- back

    saddle_brown = (100, 50, 20, 255)
    dark_brown = (70, 35, 15, 255)
    strap_brown = (80, 40, 15, 255)
    metal = (200, 200, 200, 255)

    # Saddle seat on the back (up face)
    draw.rectangle([19, 0, 25, 11], fill=saddle_brown)
    draw.rectangle([19, 0, 25, 1], fill=dark_brown)    # front edge
    draw.rectangle([19, 10, 25, 11], fill=dark_brown)  # back edge

    # Side straps (west and east faces)
    draw.rectangle([5, 12, 7, 19], fill=strap_brown)   # west/right side
    draw.rectangle([24, 12, 26, 19], fill=strap_brown) # east/left side

    # Front and back straps (north and south faces)
    draw.rectangle([14, 12, 16, 19], fill=strap_brown) # north/front
    draw.rectangle([33, 12, 35, 19], fill=strap_brown) # south/back

    # Stirrups (gray metal loops under the straps)
    draw.rectangle([4, 17, 8, 18], fill=metal)
    draw.rectangle([23, 17, 27, 18], fill=metal)

    return img


def make_spawn_egg(base, highlight, shadow, spots, spots_shadow):
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    egg_matrix = [
        [0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0],
        [0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0],
        [0,0,0,0,0,0,2,2,2,2,0,0,0,0,0,0],
        [0,0,0,0,0,2,1,1,1,1,3,0,0,0,0,0],
        [0,0,0,0,2,1,1,4,4,1,1,3,0,0,0,0],
        [0,0,0,2,1,1,4,5,5,4,1,1,3,0,0,0],
        [0,0,2,1,1,1,5,5,5,1,1,1,1,3,0,0],
        [0,0,2,1,4,4,1,1,1,4,4,1,1,3,0,0],
        [0,0,2,1,4,5,1,1,1,4,5,1,1,3,0,0],
        [0,0,2,1,1,5,1,1,1,1,5,1,1,3,0,0],
        [0,0,2,1,1,1,1,1,4,4,1,1,1,3,0,0],
        [0,0,0,2,1,1,1,4,5,5,4,1,3,0,0,0],
        [0,0,0,0,2,1,1,5,5,5,1,3,0,0,0,0],
        [0,0,0,0,0,2,1,1,1,1,3,0,0,0,0,0],
        [0,0,0,0,0,0,3,3,3,3,0,0,0,0,0,0],
        [0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0]
    ]
    for y in range(16):
        for x in range(16):
            val = egg_matrix[y][x]
            if val == 1:
                img.putpixel((x, y), base + (255,))
            elif val == 2:
                img.putpixel((x, y), highlight + (255,))
            elif val == 3:
                img.putpixel((x, y), shadow + (255,))
            elif val == 4:
                img.putpixel((x, y), spots + (255,))
            elif val == 5:
                img.putpixel((x, y), spots_shadow + (255,))
    return img

if __name__ == "__main__":
    # Block textures
    save(wood_side(), "block/baobab_log.png")
    save(wood_top(), "block/baobab_log_top.png")
    save(wood_side(dark=(180, 120, 70), light=(210, 150, 90)), "block/stripped_baobab_log.png")
    save(wood_top(ring=(200, 140, 80), center=(230, 170, 110)), "block/stripped_baobab_log_top.png")
    save(planks(), "block/baobab_planks.png")
    save(leaves(), "block/baobab_leaves.png")
    save(sapling(), "block/baobab_sapling.png")

    # Entity textures
    # Ostrich texture must be 128x64 because the chest layer uses texOffs(64, 0).
    save(entity_texture("ostrich", (190, 160, 110), size=(128, 64)), "entity/ostrich.png")
    save(entity_texture("antelope", (190, 150, 100)), "entity/antelope.png")
    save(saddle_texture(), "entity/ostrich_saddle.png")

    # Spawn eggs
    save(make_spawn_egg((195, 160, 110), (223, 190, 143), (167, 129, 80), (75, 60, 42), (49, 39, 27)), "item/ostrich_spawn_egg.png")
    save(make_spawn_egg((183, 125, 92), (217, 155, 119), (150, 96, 63), (226, 210, 193), (187, 168, 150)), "item/antelope_spawn_egg.png")

    # Mod icon
    icon = Image.new("RGBA", (128, 128), (210, 180, 100))
    save(icon, "icon.png")
