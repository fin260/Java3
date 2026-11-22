@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not exist out mkdir out
javac -encoding UTF-8 -d out src\main\java\pr3\events\ButtonCalculator.java src\main\java\pr3\events\CountryChooser.java src\main\java\pr3\events\NestedClassesDemo.java src\main\java\pr3\events\OperationsCalculator.java src\main\java\pr3\events\TextEditorMenu.java src\main\java\pr3\gui\FootballScore.java src\main\java\pr3\gui\FrameAnimation.java src\main\java\pr3\gui\ImagePathViewer.java src\main\java\pr3\gui\RandomShapes.java src\main\java\pr3\statics\Circle.java src\main\java\pr3\statics\StopWatch.java src\main\java\pr3\statics\Task1StaticAccess.java src\main\java\pr3\statics\Task2StaticKeywords.java src\main\java\pr3\statics\Task3StaticRules.java src\main\java\pr3\statics\Task4DateArray.java src\main\java\pr3\statics\Task5CircleArray.java src\main\java\pr3\statics\Task6StopWatch.java
if errorlevel 1 (pause & exit /b 1)
echo 1. Ч1-1 - pr3.gui.FootballScore
echo 2. Ч1-2 - pr3.gui.RandomShapes
echo 3. Ч1-3 - pr3.gui.ImagePathViewer
echo 4. Ч1-4 - pr3.gui.FrameAnimation
echo 5. Ч2-1 - pr3.statics.Task1StaticAccess
echo 6. Ч2-2 - pr3.statics.Task2StaticKeywords
echo 7. Ч2-3 - pr3.statics.Task3StaticRules
echo 8. Ч2-4 - pr3.statics.Task4DateArray
echo 9. Ч2-5 - pr3.statics.Task5CircleArray
echo 10. Ч2-6 - pr3.statics.Task6StopWatch
echo 11. Ч3-1 - pr3.events.OperationsCalculator
echo 12. Ч3-2 - pr3.events.CountryChooser
echo 13. Ч3-3 - pr3.events.TextEditorMenu
echo 14. Ч3-4 - pr3.events.ButtonCalculator
echo 15. Теория - pr3.events.NestedClassesDemo
set /p choice=Номер: 
if "%choice%"=="1" java -cp out pr3.gui.FootballScore
if "%choice%"=="2" java -cp out pr3.gui.RandomShapes
if "%choice%"=="3" java -cp out pr3.gui.ImagePathViewer
if "%choice%"=="4" java -cp out pr3.gui.FrameAnimation
if "%choice%"=="5" java -cp out pr3.statics.Task1StaticAccess
if "%choice%"=="6" java -cp out pr3.statics.Task2StaticKeywords
if "%choice%"=="7" java -cp out pr3.statics.Task3StaticRules
if "%choice%"=="8" java -cp out pr3.statics.Task4DateArray
if "%choice%"=="9" java -cp out pr3.statics.Task5CircleArray
if "%choice%"=="10" java -cp out pr3.statics.Task6StopWatch
if "%choice%"=="11" java -cp out pr3.events.OperationsCalculator
if "%choice%"=="12" java -cp out pr3.events.CountryChooser
if "%choice%"=="13" java -cp out pr3.events.TextEditorMenu
if "%choice%"=="14" java -cp out pr3.events.ButtonCalculator
if "%choice%"=="15" java -cp out pr3.events.NestedClassesDemo
pause
