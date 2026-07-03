from PIL import Image
import os

OUT = "src/main/resources/assets/savanna_update/textures/item"
os.makedirs(OUT, exist_ok=True)
img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))

P = {
    'd': (30, 25, 20),
    'l': (70, 65, 55),
    'm': (50, 45, 40),
}

rows = [
    '................',
    '.........d......',
    '........ld......',
    '........ld......',
    '.......ld.......',
    '......mld.......',
    '......mld.......',
    '.....mld........',
    '....mmld........',
    '....mmd.........',
    '...mmld.........',
    '..mmmd..........',
    '..mmd...........',
    '.mmd............',
    '................',
    '................',
]

for y, row in enumerate(rows):
    for x, ch in enumerate(row):
        if ch != '.':
            img.putpixel((x, y), P[ch] + (255,))

img.save(f"{OUT}/antelope_horn.png")
