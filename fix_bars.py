import re

with open('app/src/main/java/com/example/MainActivity.kt', 'r') as f:
    content = f.read()

content = content.replace(
    'Box(modifier = Modifier.fillMaxWidth(0.82f).background(PlasmaViolet))',
    'Box(modifier = Modifier.fillMaxHeight().fillMaxWidth(0.82f).background(PlasmaViolet))'
)

content = content.replace(
    'Box(modifier = Modifier.fillMaxWidth(0.71f).background(EmeraldNeon))',
    'Box(modifier = Modifier.fillMaxHeight().fillMaxWidth(0.71f).background(EmeraldNeon))'
)

with open('app/src/main/java/com/example/MainActivity.kt', 'w') as f:
    f.write(content)
