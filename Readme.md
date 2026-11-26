DirX Training Screenshot Automation

Automated generation of screenshots for DirX Directory Manager training material.

Environment
Windows
DirX Directory Manager 3.3
Java 21
Maven
AssertJ Swing
JUnit 4
Purpose
The automation reproduces application states used in the DirX training material and generates screenshots for PowerPoint updates.

Setup
Set the Directory Manager admin password:

$env:DIRX_ADMIN_PASSWORD="..."

Run the tests in PowerShell:
mvn test

Screenshot naming:
Screenshots follow this convention:
DXD_06_Slide009_01.png
DXD: DirX Directory
06: training slide deck
Slide009: slide number
01: screenshot number on the slide

Project structure:
DirectoryManagerDriver – reusable Swing functions for automation
DirectoryTrainingScreenshots – screenshot scenarios and preparation
DirectoryManagerDebug – diagnostic utilities 