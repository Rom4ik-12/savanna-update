import json
import uuid

def generate_uuid():
    return str(uuid.uuid4())

def convert_to_bbmodel():
    model = {
        "meta": {
            "format_version": "4.12",
            "model_format": "modded_entity",
            "box_uv": True
        },
        "name": "ostrich",
        "resolution": {
            "width": 128,
            "height": 64
        },
        "elements": [],
        "outliner": []
    }

    # Hierarchy and data from OstrichModel_for_Blockbench.java
    bones = {
        "root": {"parent": None, "offset": [0.0, 14.0, 0.0], "cubes": [
            {"uv": [0, 0], "box": [-3.5, -8.0, -6.0, 7.0, 8.0, 12.0]}
        ]},
        "head": {"parent": "root", "offset": [0.0, -7.0, -5.0], "cubes": [
            {"uv": [0, 20], "box": [-1.5, -10.0, -1.5, 3.0, 10.0, 3.0]},
            {"uv": [12, 20], "box": [-1.0, -9.5, -3.5, 2.0, 2.0, 2.0]}
        ]},
        "left_leg": {"parent": "root", "offset": [-2.0, 0.0, 2.0], "cubes": [
            {"uv": [36, 0], "box": [-1.0, 0.0, -1.0, 2.0, 10.0, 2.0]}
        ]},
        "right_leg": {"parent": "root", "offset": [2.0, 0.0, 2.0], "cubes": [
            {"uv": [36, 0], "box": [-1.0, 0.0, -1.0, 2.0, 10.0, 2.0]}
        ]},
        "left_wing": {"parent": "root", "offset": [3.5, -5.0, -3.0], "cubes": [
            {"uv": [44, 0], "box": [0.0, -2.0, -1.0, 1.0, 6.0, 8.0]}
        ]},
        "right_wing": {"parent": "root", "offset": [-3.5, -5.0, -3.0], "cubes": [
            {"uv": [44, 0], "box": [-1.0, -2.0, -1.0, 1.0, 6.0, 8.0]}
        ]}
    }

    def get_global_offset(bone_name):
        curr = bone_name
        gx, gy, gz = 0.0, 0.0, 0.0
        while curr is not None:
            ox, oy, oz = bones[curr]["offset"]
            gx += ox
            gy += oy
            gz += oz
            curr = bones[curr]["parent"]
        return gx, gy, gz

    outliner_nodes = {}

    for b_name, b_data in bones.items():
        gx, gy, gz = get_global_offset(b_name)
        bb_origin = [-gx, 24 - gy, gz]
        
        bone_uuid = generate_uuid()
        bone_node = {
            "name": b_name,
            "uuid": bone_uuid,
            "export": True,
            "isOpen": True,
            "origin": bb_origin,
            "children": []
        }
        outliner_nodes[b_name] = bone_node
        
        for cube in b_data["cubes"]:
            bx, by, bz, bw, bh, bd = cube["box"]
            uvx, uvy = cube["uv"]
            
            c_from = [bb_origin[0] - bx - bw, bb_origin[1] - by - bh, bb_origin[2] + bz]
            c_to = [bb_origin[0] - bx, bb_origin[1] - by, bb_origin[2] + bz + bd]
            
            cube_uuid = generate_uuid()
            element = {
                "name": "cube",
                "uuid": cube_uuid,
                "type": "cube",
                "origin": bb_origin,
                "from": c_from,
                "to": c_to,
                "uv_offset": [uvx, uvy],
                "faces": {
                    "north": {"uv": [0,0,0,0], "texture": "#0"},
                    "east": {"uv": [0,0,0,0], "texture": "#0"},
                    "south": {"uv": [0,0,0,0], "texture": "#0"},
                    "west": {"uv": [0,0,0,0], "texture": "#0"},
                    "up": {"uv": [0,0,0,0], "texture": "#0"},
                    "down": {"uv": [0,0,0,0], "texture": "#0"}
                }
            }
            model["elements"].append(element)
            bone_node["children"].append(cube_uuid)

    # Build hierarchy
    for b_name, b_node in outliner_nodes.items():
        parent = bones[b_name]["parent"]
        if parent is None:
            model["outliner"].append(b_node)
        else:
            outliner_nodes[parent]["children"].append(b_node)

    with open("ostrich.bbmodel", "w") as f:
        json.dump(model, f, indent=4)

    print("Created ostrich.bbmodel successfully!")

if __name__ == "__main__":
    convert_to_bbmodel()
