"""Forward engineering: UML class model -> compilable Java sources."""
import json
from pathlib import Path
root = Path(__file__).resolve().parents[1]
model = json.loads((root / 'model/classes.json').read_text(encoding='utf-8'))
for c in model['classes']:
    header = 'public ' + ('abstract ' if c['abstract'] else '') + 'class ' + c['name']
    if c['parent']:
        header += ' extends ' + c['parent']
    lines = ['import java.util.*;', 'import java.time.LocalDate;', '', header + ' {']
    lines += ['    ' + field + ';' for field in c['fields']]
    for op in c['operations']:
        lines += ['', '    ' + op['signature'] + ' {']
        lines += ['        ' + line for line in op['body'].splitlines()]
        lines += ['    }']
    lines += ['}', '']
    (root / 'src' / (c['name'] + '.java')).write_text('\n'.join(lines), encoding='utf-8')
print(f"Generated {len(model['classes'])} Java classes")
