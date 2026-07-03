#!/usr/bin/env python3
import os
from PIL import Image, ImageDraw

# Artifacts output directory
ARTIFACT_DIR = "/home/rom4ik/.gemini/antigravity/brain/c5ddbd05-ce44-4c39-8619-708f6c3ef625"
PROJECT_DIR = "uv_layouts"
os.makedirs(ARTIFACT_DIR, exist_ok=True)
os.makedirs(PROJECT_DIR, exist_ok=True)

def draw_face(draw, u, v, w, h, color, text, scale=16):
    x1, y1 = u * scale, v * scale
    x2, y2 = (u + w) * scale, (v + h) * scale
    # draw filled rectangle
    draw.rectangle([x1, y1, x2, y2], fill=color + (120,), outline=color + (255,), width=2)
    
    # draw centered text using fixed estimates for letter width/height
    text_w = len(text) * 6
    text_h = 10
    cx = (x1 + x2) // 2 - text_w // 2
    cy = (y1 + y2) // 2 - text_h // 2
    draw.text((cx, cy), text, fill=(255, 255, 255, 255))

def generate_map(name, faces, size=(64, 64), scale=16):
    width = size[0] * scale
    height = size[1] * scale
    img = Image.new("RGBA", (width, height), (30, 30, 30, 255))
    draw = ImageDraw.Draw(img)

    # Draw grid
    for x in range(0, width, scale):
        draw.line([(x, 0), (x, height)], fill=(50, 50, 50, 255), width=1)
    for y in range(0, height, scale):
        draw.line([(0, y), (width, y)], fill=(50, 50, 50, 255), width=1)

    # Draw major grid lines every 8 texture pixels
    for x in range(0, width, scale * 8):
        draw.line([(x, 0), (x, height)], fill=(70, 70, 70, 255), width=2)
    for y in range(0, height, scale * 8):
        draw.line([(0, y), (width, y)], fill=(70, 70, 70, 255), width=2)

    # Draw faces
    for u, v, w, h, color, text in faces:
        draw_face(draw, u, v, w, h, color, text, scale)

    # Draw pixel coordinate rulers at the top and left
    for tx in range(0, size[0], 4):
        x = tx * scale
        draw.text((x + 2, 2), str(tx), fill=(180, 180, 180, 255))
    for ty in range(0, size[1], 4):
        y = ty * scale
        draw.text((2, y + 2), str(ty), fill=(180, 180, 180, 255))

    out_artifact = os.path.join(ARTIFACT_DIR, f"{name}_uv_map.png")
    out_project = os.path.join(PROJECT_DIR, f"{name}_uv_map.png")
    img.save(out_artifact)
    img.save(out_project)
    print(f"Generated helper UV map: {out_artifact}")
    print(f"Generated helper UV map: {out_project}")

def generate_64_template(name, faces, size=(64, 64)):
    img = Image.new("RGBA", size, (30, 30, 30, 255))
    draw = ImageDraw.Draw(img)
    for u, v, w, h, color, text in faces:
        draw.rectangle([u, v, u + w - 1, v + h - 1], fill=color + (80,), outline=color + (255,))
    
    out_artifact = os.path.join(ARTIFACT_DIR, f"{name}_template_64.png")
    out_project = os.path.join(PROJECT_DIR, f"{name}_template_64.png")
    img.save(out_artifact)
    img.save(out_project)
    print(f"Generated 64x64 template: {out_project}")

# Ostrich faces
ostrich_faces = [
    # Body (Red)
    (12, 0, 7, 12, (200, 60, 60), "Body Top"),
    (19, 0, 7, 12, (200, 60, 60), "Body Btm"),
    (0, 12, 12, 8, (200, 60, 60), "Body R"),
    (12, 12, 7, 8, (200, 60, 60), "Body F"),
    (19, 12, 12, 8, (200, 60, 60), "Body L"),
    (31, 12, 7, 8, (200, 60, 60), "Body B"),
    
    # Neck/Head Lower (Green)
    (3, 20, 3, 3, (60, 180, 60), "Neck T"),
    (6, 20, 3, 3, (60, 180, 60), "Neck B"),
    (0, 23, 3, 10, (60, 180, 60), "Neck R"),
    (3, 23, 3, 10, (60, 180, 60), "Neck F"),
    (6, 23, 3, 10, (60, 180, 60), "Neck L"),
    (9, 23, 3, 10, (60, 180, 60), "Neck B"),

    # Beak/Head Upper (Yellow)
    (14, 20, 2, 2, (180, 180, 60), "Beak T"),
    (16, 20, 2, 2, (180, 180, 60), "Beak B"),
    (12, 22, 2, 2, (180, 180, 60), "Beak R"),
    (14, 22, 2, 2, (180, 180, 60), "Beak F"),
    (16, 22, 2, 2, (180, 180, 60), "Beak L"),
    (18, 22, 2, 2, (180, 180, 60), "Beak B"),

    # Legs (Blue)
    (38, 0, 2, 2, (60, 60, 200), "Leg T"),
    (40, 0, 2, 2, (60, 60, 200), "Leg B"),
    (36, 2, 2, 10, (60, 60, 200), "Leg R"),
    (38, 2, 2, 10, (60, 60, 200), "Leg F"),
    (40, 2, 2, 10, (60, 60, 200), "Leg L"),
    (42, 2, 2, 10, (60, 60, 200), "Leg B"),

    # Wings (Cyan)
    (52, 0, 1, 8, (60, 180, 180), "Wing T"),
    (53, 0, 1, 8, (60, 180, 180), "Wing B"),
    (44, 8, 8, 6, (60, 180, 180), "Wing R"),
    (52, 8, 1, 6, (60, 180, 180), "Wing F"),
    (53, 8, 8, 6, (60, 180, 180), "Wing L"),
    (61, 8, 1, 6, (60, 180, 180), "Wing B"),
]

# Antelope faces
antelope_faces = [
    # Body (Orange)
    (14, 0, 5, 14, (200, 120, 60), "Body T"),
    (19, 0, 5, 14, (200, 120, 60), "Body B"),
    (0, 14, 14, 6, (200, 120, 60), "Body R"),
    (14, 14, 5, 6, (200, 120, 60), "Body F"),
    (19, 14, 14, 6, (200, 120, 60), "Body L"),
    (33, 14, 5, 6, (200, 120, 60), "Body Bck"),

    # Head (Cyan)
    (6, 20, 4, 6, (60, 160, 200), "Head T"),
    (10, 20, 4, 6, (60, 160, 200), "Head B"),
    (0, 26, 6, 5, (60, 160, 200), "Head R"),
    (6, 26, 4, 5, (60, 160, 200), "Head F"),
    (10, 26, 6, 5, (60, 160, 200), "Head L"),
    (16, 26, 4, 5, (60, 160, 200), "Head Bck"),

    # Snout (Light Green)
    (22, 20, 3, 2, (150, 200, 60), "Snout T"),
    (25, 20, 3, 2, (150, 200, 60), "Snout B"),
    (20, 22, 2, 2, (150, 200, 60), "Snout R"),
    (22, 22, 3, 2, (150, 200, 60), "Snout F"),
    (25, 22, 2, 2, (150, 200, 60), "Snout L"),
    (27, 22, 3, 2, (150, 200, 60), "Snout Bck"),

    # Horns (Magenta)
    (37, 0, 1, 1, (180, 60, 180), "Horn T"),
    (38, 0, 1, 1, (180, 60, 180), "Horn B"),
    (36, 1, 1, 7, (180, 60, 180), "Horn R"),
    (37, 1, 1, 7, (180, 60, 180), "Horn F"),
    (38, 1, 1, 7, (180, 60, 180), "Horn L"),
    (39, 1, 1, 7, (180, 60, 180), "Horn B"),

    # Legs (Green)
    (42, 0, 2, 2, (60, 200, 120), "Leg T"),
    (44, 0, 2, 2, (60, 200, 120), "Leg B"),
    (40, 2, 2, 7, (60, 200, 120), "Leg R"),
    (42, 2, 2, 7, (60, 200, 120), "Leg F"),
    (44, 2, 2, 7, (60, 200, 120), "Leg L"),
    (46, 2, 2, 7, (60, 200, 120), "Leg B"),
]

generate_map("ostrich", ostrich_faces)
generate_map("antelope", antelope_faces)
generate_64_template("ostrich", ostrich_faces)
generate_64_template("antelope", antelope_faces)
