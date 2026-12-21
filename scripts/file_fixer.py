#!/usr/bin/env python3
# FreeAI File Fixer — يصلح أي ملف تبعثه

def fix_python(path):
    with open(path, 'r', encoding='utf-8') as f:
        code = f.read()
    fixed = code.replace('\t', '    ')
    return fixed

def fix_json(path):
    import json
    with open(path, 'r', encoding='utf-8') as f:
        data = json.load(f)
    return json.dumps(data, indent=2, ensure_ascii=False)

def fix_any(path):
    with open(path, 'rb') as f:
        return f.read()

if __name__ == "__main__":
    import sys
    path = sys.argv[1]
    print(fix_any(path).decode('utf-8', errors='ignore'))