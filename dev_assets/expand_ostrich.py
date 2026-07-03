from PIL import Image

chest_img = Image.open("assets/minecraft/textures/entity/chest/normal.png").convert("RGBA")
path = "src/main/resources/assets/savanna_update/textures/entity/ostrich.png"
ostrich_img = Image.open(path).convert("RGBA")

new_img = Image.new("RGBA", (128, 64), (0, 0, 0, 0))
new_img.paste(ostrich_img, (0, 0))

# Paste chest at x=64, y=0
new_img.paste(chest_img, (64, 0))
new_img.save(path)
print("Expanded ostrich.png to 128x64 and added chest texture!")
