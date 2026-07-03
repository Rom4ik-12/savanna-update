import urllib.request
from PIL import Image
import os

url = "https://raw.githubusercontent.com/InventivetalentDev/minecraft-assets/1.21/assets/minecraft/textures/entity/wandering_trader.png"
path = "src/main/resources/assets/savanna_update/textures/entity/nomad.png"
os.makedirs(os.path.dirname(path), exist_ok=True)
urllib.request.urlretrieve(url, path)

img = Image.open(path).convert("RGBA")
pixels = img.load()
for y in range(img.height):
    for x in range(img.width):
        r, g, b, a = pixels[x, y]
        if a > 0:
            # If it's blue-ish (cloak)
            if b > r and b > g:
                # convert blue to orange/yellow
                new_r = b
                new_g = int(b * 0.7)
                new_b = int(r * 0.5)
                pixels[x, y] = (new_r, new_g, new_b, a)

img.save(path)
print("Nomad texture generated.")
