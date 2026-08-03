import re

with open('app/src/main/java/com/example/MainActivity.kt', 'r') as f:
    content = f.read()

# Define new colors
colors = """
val BorderPurple = Color(0xFF6E00FF)
val BorderCyan = Color(0xFF00E5FF)
val BorderBlue = Color(0xFF007BFF)
val TextGray = Color(0xFFA0A0A0)
"""

with open('app/src/main/java/com/example/ui/HomeScreen.kt', 'r') as f:
    new_home = f.read()

# Extract from @Composable fun HomeScreen to the end
new_home_code = new_home[new_home.find('@Composable\nfun HomeScreen'):]
new_home_code = colors + "\n" + new_home_code

# Find the start of HomeScreen
start_idx = content.find('@Composable\nfun HomeScreen')
# Find the start of // Components
end_idx = content.find('// ----------------------------------------------------\n// Components', start_idx)

if start_idx != -1 and end_idx != -1:
    new_content = content[:start_idx] + new_home_code + "\n\n" + content[end_idx:]
    # Now remove the old Components (CyberCard, QuickActionBtn) we don't need anymore
    # but let's keep HologramMenu
    # Actually, let's just write new_content to MainActivity.kt
    with open('app/src/main/java/com/example/MainActivity.kt', 'w') as f:
        f.write(new_content)
    print("Replaced HomeScreen successfully")
else:
    print(f"Could not find indices: start={start_idx}, end={end_idx}")
