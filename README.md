# SER120 Project 2

An interactive Java scene built with the **Wheels library** for my sophomore Software Engineering class (SER120).

## What It Does

This project is an interactive graphical scene featuring:

- **A clam** that opens and closes when you click the top shell, using a `Clickable` interface implemented by the `Clam` class
- **A draggable fish** that you can click and drag around the scene, with the entire fish updating position as it moves
- **Bubbles** rendered with layered ellipses to create a shiny, realistic look

## How It Works

The clam uses a `ClickableShell` that calls a `handleClick` method when clicked, swapping the top shell to simulate opening and closing over the bottom shell and pearl.

The fish uses a draggable ellipse that tracks mouse movement and updates the position of the whole fish together.

## Built With

- Java
- Wheels Library
- Eclipse IDE

## Course

SER120 — Software Engineering, Sophomore Year
