"""Reverse engineering: compiled class files -> PlantUML, with domain multiplicities from the model."""
import json, re, subprocess
from pathlib import Path
root = Path(__file__).resolve().parents[1]
model = json.loads((root / 'model/classes.json').read_text(encoding='utf-8'))
lines = ['@startuml', 'title Университетская информационная система — классы (reverse engineering)', 'skinparam classAttributeIconSize 0', 'skinparam linetype ortho', 'skinparam shadowing false', 'hide empty members']
for c in model['classes']:
    name = c['name']
    raw = subprocess.check_output(['javap', '-p', '-classpath', str(root / 'build'), name], text=True)
    declaration = next(s for s in raw.splitlines() if 'class ' in s and s.endswith('{'))
    lines.append(('abstract class ' if 'abstract class' in declaration else 'class ') + name + ' {')
    for row in raw.splitlines():
        row = row.strip().rstrip(';')
        if not re.match(r'(public|protected|private) ', row) or row.endswith('{') or 'lambda$' in row:
            continue
        row = row.replace('java.lang.', '').replace('java.util.', '').replace('java.time.', '')
        row = re.sub(r'^(public|protected|private) ', lambda m: {'public':'+','protected':'#','private':'-'}[m[1]], row)
        row = row.replace('static ', '{static} ').replace('final ', '')
        lines.append('  ' + row)
    lines.append('}')
    if ' extends ' in declaration:
        lines.append(name + ' --|> ' + declaration.split(' extends ')[1].split()[0])
for a,b,kind,left,right,label in model['relations']:
    lines.append(f'{a} "{left}" {kind} "{right}" {b} : {label}')
lines.append('@enduml')
(root / 'uml/class-diagram.puml').write_text('\n'.join(lines)+'\n', encoding='utf-8')
print('Reverse engineering: uml/class-diagram.puml')
