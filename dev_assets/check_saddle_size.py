from PIL import Image
path = "/mnt/win_g/Projects/Minecraft/savanna-update/src/main/resources/assets/savanna_update/textures/entity/ostrich_saddle.png"
img = Image.open(path)
print(img.size)
