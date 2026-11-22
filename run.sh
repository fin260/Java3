#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -encoding UTF-8 -d out src/main/java/pr3/gui/*.java src/main/java/pr3/statics/*.java src/main/java/pr3/events/*.java
echo "Доступные программы:"
echo " 1. Ч1-1 — pr3.gui.FootballScore"
echo " 2. Ч1-2 — pr3.gui.RandomShapes"
echo " 3. Ч1-3 — pr3.gui.ImagePathViewer"
echo " 4. Ч1-4 — pr3.gui.FrameAnimation"
echo " 5. Ч2-1 — pr3.statics.Task1StaticAccess"
echo " 6. Ч2-2 — pr3.statics.Task2StaticKeywords"
echo " 7. Ч2-3 — pr3.statics.Task3StaticRules"
echo " 8. Ч2-4 — pr3.statics.Task4DateArray"
echo " 9. Ч2-5 — pr3.statics.Task5CircleArray"
echo "10. Ч2-6 — pr3.statics.Task6StopWatch"
echo "11. Ч3-1 — pr3.events.OperationsCalculator"
echo "12. Ч3-2 — pr3.events.CountryChooser"
echo "13. Ч3-3 — pr3.events.TextEditorMenu"
echo "14. Ч3-4 — pr3.events.ButtonCalculator"
echo "15. Теория — pr3.events.NestedClassesDemo"
read -rp "Номер: " choice
case "$choice" in
 1) java -cp out pr3.gui.FootballScore ;;
 2) java -cp out pr3.gui.RandomShapes ;;
 3) java -cp out pr3.gui.ImagePathViewer ;;
 4) java -cp out pr3.gui.FrameAnimation ;;
 5) java -cp out pr3.statics.Task1StaticAccess ;;
 6) java -cp out pr3.statics.Task2StaticKeywords ;;
 7) java -cp out pr3.statics.Task3StaticRules ;;
 8) java -cp out pr3.statics.Task4DateArray ;;
 9) java -cp out pr3.statics.Task5CircleArray ;;
 10) java -cp out pr3.statics.Task6StopWatch ;;
 11) java -cp out pr3.events.OperationsCalculator ;;
 12) java -cp out pr3.events.CountryChooser ;;
 13) java -cp out pr3.events.TextEditorMenu ;;
 14) java -cp out pr3.events.ButtonCalculator ;;
 15) java -cp out pr3.events.NestedClassesDemo ;;
 *) echo "Неверный номер"; exit 1 ;;
esac
