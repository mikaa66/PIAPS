import subprocess
from pathlib import Path
root = Path(__file__).resolve().parents[1]
commands = '\n'.join(['1','2','102','Цифровой университет','40','2','102','Цифровой университет','40','2','103','Цифровой университет','0','2','999','Цифровой университет','5','2','103','Нет проекта','5','3','102','ПИ','4','103','202','4','102','202','1','0',''])
r = subprocess.run(['java','-cp',str(root/'build'),'ConsoleApp'], input=commands, capture_output=True, text=True, check=True, encoding='utf-8')
for phrase in ['Сотрудников: 3','Участие зарегистрировано','Сотрудник уже участвует в проекте','Часы должны быть положительными','Научный сотрудник не найден','Проект не найден','Кафедра назначена','Курс назначен','Сотрудник не преподаватель','кафедры: [ИС, ПИ]','202 Java','Иван Петров → Цифровой университет | 40 ч']:
    assert phrase in r.stdout, phrase
assert r.stdout.count('Участие зарегистрировано') == 1
print('OK: 4 use cases, 5 error cases, final data verified')
