import os
import re

base_dir = r'd:\Programming\Java Language\GITHUB\Iteemo\Project\iteemo'

def process_file(filepath, pkg_name, imports_to_add):
    with open(filepath, 'r', encoding='utf-8') as f:
        content = f.read()

    # Replace package
    if pkg_name:
        content = re.sub(r'package\s+com\.iteemo;', f'package {pkg_name};', content)

    # Insert imports right after the package declaration
    if imports_to_add:
        imports_str = '\n'.join([f'import {i};' for i in imports_to_add]) + '\n'
        if 'package ' in content:
            content = re.sub(r'(package\s+[a-zA-Z0-9_.]+;)', r'\1\n\n' + imports_str, content)
        else:
            content = imports_str + '\n' + content

    with open(filepath, 'w', encoding='utf-8') as f:
        f.write(content)

# Source files
src_map = {
    'model': ('com.iteemo.model', []),
    'datastructures': ('com.iteemo.datastructures', ['com.iteemo.model.Item']),
    'db': ('com.iteemo.db', ['com.iteemo.model.Item', 'com.iteemo.datastructures.DLL']),
    'core': ('com.iteemo.core', ['com.iteemo.model.Item', 'com.iteemo.datastructures.*', 'com.iteemo.db.*']),
    'ui': ('com.iteemo.ui', ['com.iteemo.model.*', 'com.iteemo.datastructures.*', 'com.iteemo.core.*', 'com.iteemo.db.*'])
}

for subdir, (pkg, imports) in src_map.items():
    dir_path = os.path.join(base_dir, 'src', 'main', 'java', 'com', 'iteemo', subdir)
    if os.path.exists(dir_path):
        for fname in os.listdir(dir_path):
            if fname.endswith('.java'):
                process_file(os.path.join(dir_path, fname), pkg, imports)

# Main.java
main_path = os.path.join(base_dir, 'src', 'main', 'java', 'com', 'iteemo', 'Main.java')
if os.path.exists(main_path):
    process_file(main_path, None, ['com.iteemo.model.*', 'com.iteemo.datastructures.*', 'com.iteemo.db.*', 'com.iteemo.core.*', 'com.iteemo.ui.*'])

# Test files
test_map = {
    'datastructures': ('com.iteemo.datastructures', ['com.iteemo.model.Item']),
    'core': ('com.iteemo.core', ['com.iteemo.model.Item', 'com.iteemo.datastructures.*'])
}

for subdir, (pkg, imports) in test_map.items():
    dir_path = os.path.join(base_dir, 'src', 'test', 'java', 'com', 'iteemo', subdir)
    if os.path.exists(dir_path):
        for fname in os.listdir(dir_path):
            if fname.endswith('.java'):
                process_file(os.path.join(dir_path, fname), pkg, imports)

print("Refactoring applied.")
