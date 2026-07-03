#!/usr/bin/env python3
import os
import random
from PIL import Image, ImageDraw

random.seed(1337)

OSTRICH_PATH = "src/main/resources/assets/savanna_update/textures/entity/ostrich.png"
ANTELOPE_PATH = "src/main/resources/assets/savanna_update/textures/entity/antelope.png"

def paint_face(draw, u, v, w, h, base_color, noise_colors=None, noise_prob=0.3):
    draw.rectangle([u, v, u + w - 1, v + h - 1], fill=base_color)
    if noise_colors:
        for y in range(v, v + h):
            for x in range(u, u + w):
                if random.random() < noise_prob:
                    draw.point((x, y), fill=random.choice(noise_colors))

def make_ostrich():
    img = Image.new("RGBA", (64, 64), (0, 0, 0, 0))
    draw = ImageDraw.Draw(img)
    
    # Colors
    black_base = (35, 35, 38, 255)
    black_noise = [(25, 25, 28, 255), (45, 45, 48, 255), (30, 30, 32, 255)]
    
    skin_base = (235, 185, 165, 255)
    skin_noise = [(225, 175, 155, 255), (245, 195, 175, 255)]
    
    beak_base = (245, 160, 30, 255)
    beak_noise = [(235, 145, 20, 255), (250, 175, 45, 255)]
    
    leg_base = (210, 180, 150, 255)
    leg_noise = [(200, 170, 140, 255), (220, 190, 160, 255)]
    
    # 1. Body
    paint_face(draw, 12, 0, 7, 12, black_base, black_noise, 0.4)
    paint_face(draw, 19, 0, 7, 12, black_base, black_noise, 0.4)
    paint_face(draw, 0, 12, 12, 8, black_base, black_noise, 0.4)
    paint_face(draw, 12, 12, 7, 8, black_base, black_noise, 0.4)
    paint_face(draw, 19, 12, 12, 8, black_base, black_noise, 0.4)
    paint_face(draw, 31, 12, 7, 8, black_base, black_noise, 0.4)
    
    # 2. Neck / Head
    paint_face(draw, 3, 20, 3, 3, (245, 245, 245, 255)) # White crown
    paint_face(draw, 6, 20, 3, 3, skin_base, skin_noise, 0.3)
    paint_face(draw, 0, 23, 3, 10, skin_base, skin_noise, 0.3)
    paint_face(draw, 3, 23, 3, 10, skin_base, skin_noise, 0.3)
    paint_face(draw, 6, 23, 3, 10, skin_base, skin_noise, 0.3)
    paint_face(draw, 9, 23, 3, 10, skin_base, skin_noise, 0.3)
    
    # Draw dark feathers stripe running down the back of the neck (mane)
    for y in range(23, 33):
        color = (30, 30, 32, 255) if y % 2 == 0 else (45, 45, 48, 255)
        draw.point((10, y), fill=color)
        
    # Draw feathered transition at the base of the neck
    for x in range(0, 12):
        draw.point((x, 32), fill=(40, 40, 43, 255))
        if x % 2 == 0:
            draw.point((x, 31), fill=(95, 75, 70, 255))
    
    # Eyes on the head side faces
    # Left eye: white at (6, 24), black pupil at (7, 24)
    draw.point((6, 24), fill=(255, 255, 255, 255))
    draw.point((7, 24), fill=(10, 10, 10, 255))
    # Right eye: white at (2, 24), black pupil at (1, 24)
    draw.point((2, 24), fill=(255, 255, 255, 255))
    draw.point((1, 24), fill=(10, 10, 10, 255))
    
    # Rosy cheeks
    draw.point((6, 25), fill=(240, 140, 140, 255))
    draw.point((2, 25), fill=(240, 140, 140, 255))
    
    # 3. Beak (Updated to 2x2x2)
    paint_face(draw, 14, 20, 2, 2, beak_base, beak_noise, 0.3)
    paint_face(draw, 16, 20, 2, 2, beak_base, beak_noise, 0.3)
    paint_face(draw, 12, 22, 2, 2, beak_base, beak_noise, 0.3)
    paint_face(draw, 14, 22, 2, 2, beak_base, beak_noise, 0.3)
    paint_face(draw, 16, 22, 2, 2, beak_base, beak_noise, 0.3)
    paint_face(draw, 18, 22, 2, 2, beak_base, beak_noise, 0.3)
    
    # 4. Legs
    paint_face(draw, 38, 0, 2, 2, leg_base, leg_noise, 0.3)
    paint_face(draw, 40, 0, 2, 2, leg_base, leg_noise, 0.3)
    paint_face(draw, 36, 2, 2, 10, leg_base, leg_noise, 0.3)
    paint_face(draw, 38, 2, 2, 10, leg_base, leg_noise, 0.3)
    paint_face(draw, 40, 2, 2, 10, leg_base, leg_noise, 0.3)
    paint_face(draw, 42, 2, 2, 10, leg_base, leg_noise, 0.3)
    # Claws
    draw.rectangle([36, 11, 43, 11], fill=(90, 85, 80, 255))
    
    # 5. Wings (Black with white tips)
    paint_face(draw, 52, 0, 1, 8, black_base, black_noise, 0.3)
    paint_face(draw, 53, 0, 1, 8, black_base, black_noise, 0.3)
    
    # Right Wing side
    paint_face(draw, 44, 8, 8, 4, black_base, black_noise, 0.4)
    paint_face(draw, 44, 12, 8, 2, (245, 245, 245, 255), [(230, 230, 230, 255), (255, 255, 255, 255)], 0.3)
    # Left Wing side
    paint_face(draw, 53, 8, 8, 4, black_base, black_noise, 0.4)
    paint_face(draw, 53, 12, 8, 2, (245, 245, 245, 255), [(230, 230, 230, 255), (255, 255, 255, 255)], 0.3)
    
    # Wing front/back
    paint_face(draw, 52, 8, 1, 4, black_base)
    paint_face(draw, 52, 12, 1, 2, (245, 245, 245, 255))
    paint_face(draw, 61, 8, 1, 4, black_base)
    paint_face(draw, 61, 12, 1, 2, (245, 245, 245, 255))
    
    os.makedirs(os.path.dirname(OSTRICH_PATH), exist_ok=True)
    img.save(OSTRICH_PATH)
    print(f"Saved beautiful ostrich texture to {OSTRICH_PATH}")

def make_antelope():
    img = Image.new("RGBA", (64, 64), (0, 0, 0, 0))
    draw = ImageDraw.Draw(img)
    
    # Colors
    coat_base = (195, 135, 85, 255)
    coat_noise = [(185, 125, 75, 255), (205, 145, 95, 255), (190, 130, 80, 255)]
    
    stripe_color = (60, 45, 35, 255)
    belly_color = (245, 240, 230, 255)
    belly_noise = [(235, 230, 220, 255), (250, 245, 235, 255)]
    
    horn_base = (55, 55, 55, 255)
    
    # 1. Body
    paint_face(draw, 14, 0, 5, 14, coat_base, coat_noise, 0.4)
    paint_face(draw, 19, 0, 5, 14, belly_color, belly_noise, 0.3)
    
    for u in [0, 19]:
        paint_face(draw, u, 14, 14, 2, coat_base, coat_noise, 0.4)
        paint_face(draw, u, 16, 14, 1, stripe_color)
        paint_face(draw, u, 17, 14, 3, belly_color, belly_noise, 0.3)
        
    paint_face(draw, 14, 14, 5, 3, coat_base, coat_noise, 0.4)
    paint_face(draw, 14, 17, 5, 3, belly_color, belly_noise, 0.3)
    paint_face(draw, 33, 14, 5, 3, coat_base, coat_noise, 0.4)
    paint_face(draw, 33, 17, 5, 3, belly_color, belly_noise, 0.3)
    
    # 2. Head
    paint_face(draw, 6, 20, 4, 6, coat_base, coat_noise, 0.3)
    paint_face(draw, 10, 20, 4, 6, coat_base, coat_noise, 0.3)
    paint_face(draw, 0, 26, 6, 5, coat_base, coat_noise, 0.3)
    paint_face(draw, 10, 26, 6, 5, coat_base, coat_noise, 0.3)
    paint_face(draw, 6, 26, 4, 5, coat_base, coat_noise, 0.3)
    paint_face(draw, 16, 26, 4, 5, coat_base, coat_noise, 0.3)
    
    # Eyes and white stripes on face sides
    draw.point((2, 28), fill=(20, 20, 20, 255))
    draw.point((3, 28), fill=(250, 250, 250, 255))
    draw.point((4, 29), fill=(250, 250, 250, 255))
    draw.point((12, 28), fill=(20, 20, 20, 255))
    draw.point((11, 28), fill=(250, 250, 250, 255))
    draw.point((10, 29), fill=(250, 250, 250, 255))
    
    # 3. Snout
    paint_face(draw, 22, 20, 3, 2, coat_base, coat_noise, 0.3)
    paint_face(draw, 25, 20, 3, 2, coat_base, coat_noise, 0.3)
    paint_face(draw, 20, 22, 2, 2, coat_base, coat_noise, 0.3)
    paint_face(draw, 22, 22, 3, 2, coat_base, coat_noise, 0.3)
    paint_face(draw, 25, 22, 2, 2, coat_base, coat_noise, 0.3)
    paint_face(draw, 27, 22, 3, 2, coat_base, coat_noise, 0.3)
    # Black nose tip
    draw.rectangle([23, 22, 24, 23], fill=(30, 30, 30, 255))
    
    # 4. Horns (Ribbed dark gray)
    paint_face(draw, 37, 0, 1, 1, horn_base)
    paint_face(draw, 38, 0, 1, 1, horn_base)
    for y in range(1, 8):
        color = (25, 25, 25, 255) if y % 2 == 0 else (55, 55, 55, 255)
        draw.rectangle([36, y, 39, y], fill=color)
        
    # 5. Legs (golden brown + black hooves)
    paint_face(draw, 42, 0, 2, 2, coat_base)
    paint_face(draw, 44, 0, 2, 2, coat_base)
    for u in [40, 42, 44, 46]:
        paint_face(draw, u, 2, 2, 6, coat_base, coat_noise, 0.2)
        draw.rectangle([u, 8, u + 1, 8], fill=(35, 35, 35, 255))
        
    os.makedirs(os.path.dirname(ANTELOPE_PATH), exist_ok=True)
    img.save(ANTELOPE_PATH)
    print(f"Saved beautiful antelope texture to {ANTELOPE_PATH}")

SPAWN_EGGS_DIR = "src/main/resources/assets/savanna_update/textures/item"


def draw_map(img, rows, palette):
    """Draw a 16x16 image from a list of exactly 16 strings of exactly 16 chars.
    '.' = transparent (skip). Other chars looked up in palette as RGB tuples."""
    for y, row in enumerate(rows):
        for x, ch in enumerate(row):
            if ch != '.':
                img.putpixel((x, y), palette[ch] + (255,))


def make_ostrich_egg():
    """
    Pixel-art side portrait of ostrich matching vanilla 1.21+ spawn egg style.
    Side view: orange beak left, pink head/neck, black body, white wing tips, long legs.
    Light source from top-left.
    """
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))

    P = {
        'K': (20,  18,  18),   # dark egg outline
        'H': (248, 195, 172),  # skin highlight
        'S': (228, 172, 150),  # skin mid
        's': (195, 140, 118),  # skin shadow
        'W': (255, 255, 255),  # eye white
        'E': (15,  12,  10),   # eye pupil
        'O': (235, 148, 22),   # beak bright
        'o': (200, 115, 12),   # beak shadow
        'L': (62,  58,  68),   # feather highlight (lit left)
        'B': (45,  42,  48),   # feather main
        'b': (28,  26,  30),   # feather shadow (dark right)
        'F': (238, 238, 238),  # white wing feather
    }

    rows = [
        '.....KKKKKK.....',  # 0
        '...KKSSHHsSKK...',  # 1
        '..KSWHEHSsOOoK..',  # 2
        '.KSSHsSSOOOoOoK.',  # 3
        '.KSSsssOooooooK.',  # 4
        'KLLBBBBBBBsoooK.',  # 5
        'KLBBBBBBBBBBBboK',  # 6
        'KLBBBBBBBBBbbbK',  # 7
        'KLBBBBFFBBBBBbbK',  # 8
        'KLBBBFFFFFBBBbbK',  # 9
        'KLBBBBFFFBBbbbbK',  # 10
        'KLLBBBBBBBbbbbbK',  # 11
        '.KLLBBBBBBbbbbK.',  # 12
        '.KKLLBBBBBbbKKK.',  # 13
        '...KKLLBBbbKK...',  # 14
        '.....KKKKKK.....',  # 15
    ]

    draw_map(img, rows, P)

    os.makedirs(SPAWN_EGGS_DIR, exist_ok=True)
    img.save(f"{SPAWN_EGGS_DIR}/ostrich_spawn_egg.png")
    print("Saved ostrich spawn egg")


def make_antelope_egg():
    """
    Egg-shaped spawn icon matching vanilla 1.21+ style.
    Oval outline filled with antelope colors:
      horns poke above the top border
      top = golden coat (lit left), eye dot, nose hint
      middle = dark lateral stripe
      bottom = cream belly
    Light from top-left. Every row is exactly 16 chars.
    """
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))

    P = {
        'K': (42,  28,  14),   # dark outline
        'H': (52,  48,  44),   # horn dark
        'h': (78,  74,  68),   # horn light
        'I': (32,  30,  28),   # horn darkest
        'L': (225, 162, 108),  # coat highlight (lit left)
        'C': (195, 132, 80),   # coat main
        'c': (155, 98,  52),   # coat shadow (dark right)
        'W': (255, 255, 255),  # eye white
        'E': (12,  10,  8),    # eye pupil
        'N': (38,  26,  16),   # nose dark
        'T': (58,  40,  22),   # stripe
        't': (40,  28,  14),   # stripe shadow
        'B': (245, 238, 215),  # belly light
        'b': (210, 202, 178),  # belly shadow
    }

    rows = [
        '.....h..h.......',  # 0
        '....IHI.IHI.....',  # 1
        '...KHHCKKHCcK...',  # 2
        '..KLLLCCccccK...',  # 3
        '.KLLLWECcccNK...',  # 4
        '.KLLLCCCCccccK..',  # 5
        'KLLLCCCCCCccccK.',  # 6
        'KLLTTtCCCCCccccK',  # 7
        'KLLBBTTTtCCCcccK',  # 8
        'KLLBBBBTTTttcccK',  # 9
        'KLLBBBBBBBTTttcK',  # 10
        'KLLBBBBBBBBBbbbK',  # 11
        '.KLLBBBBBBbbbbK.',  # 12
        '.KKLLBBBBbbbbKK.',  # 13
        '...KKLLBBbbKK...',  # 14
        '.....KKKKKK.....',  # 15
    ]

    draw_map(img, rows, P)

    os.makedirs(SPAWN_EGGS_DIR, exist_ok=True)
    img.save(f"{SPAWN_EGGS_DIR}/antelope_spawn_egg.png")
    print("Saved antelope spawn egg")


if __name__ == "__main__":
    make_ostrich()
    make_antelope()
    make_ostrich_egg()
    make_antelope_egg()





