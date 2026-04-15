# Java Graphics & Animation 

A collection of Java miniprojects focusing on computer graphics, geometric transformations, and 3D animations using JOGL (Java OpenGL).

## Project Structure

This project contains multiple packages, each containing different exercises and miniprojects:

### Packages

- **`org.pixel`** - Basic pixel drawing and rasterization algorithms
- **`org.matrix`** - Matrix operations and geometric transformations (Exo3, Exo4)
- **`org.chaine`** - Kinematic chains and crane animations (Exo5, Exo6)
- **`org.cible`** - Basic 3D scenes and animations (Exo7, Exo8)

### Key Miniprojects

#### 1. Pixel Graphics (`org.pixel`)
- **`Test.java`** - Interactive testing environment for line and circle drawing algorithms
- **`Pixel.java`** - Basic pixel representation and segment tracing
- **`PixelEq.java`** - Enhanced pixel with equation-based segment drawing
- **`PixelCercle.java`** - Circle drawing algorithms

#### 2. Matrix Transformations (`org.matrix`)
- **`Exo3.java`** - Matrix transformation exercises
- **`Exo4.java`** - Continuous circular motion animation for ropeway cabin
- **`Matrix.java`** - Matrix operations for 3D transformations

#### 3. Kinematic Chains (`org.chaine`)
- **`Exo5.java`** - Crane barrel attachment animation
- **`Exo6.java`** - Basic kinematic chain exercises
- **`CraneScene.java`** - 3D crane scene with interactive controls

#### 4. Basic 3D Graphics (`org.cible`)
- **`Exo7.java`** - Complex 3D scene animations
- **`Exo8.java`** - basic graphics techniques
- **`RopewayScene.java`** - Ropeway/cable car simulations

## Technology Stack

- **Java 23** - Latest Java features and syntax
- **JOGL 2.3.2** - Java OpenGL bindings for 3D graphics
- **Maven** - Build and dependency management
- **AWT** - GUI framework for interactive applications

## Features

- **Interactive Graphics** - Mouse and keyboard controls for real-time manipulation
- **3D Animations** - Smooth animations using transformation matrices
- **Geometric Algorithms** - Implementation of fundamental computer graphics algorithms
- **Scene Management** - Organized 3D scene hierarchy with observers and controllers

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 23 or higher
- Maven 3.6 or higher

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd TP
```

2. Build the project:
```bash
mvn clean compile
```

3. Run specific exercises:
```bash
# Run pixel drawing tests
mvn exec:java -Dexec.mainClass="org.pixel.Test"

# Run matrix transformation exercise
mvn exec:java -Dexec.mainClass="org.matrix.Exo4"

# Run crane animation
mvn exec:java -Dexec.mainClass="org.chaine.Exo5"
```

## Usage

### Interactive Controls
- **Mouse Click** - Select points and interact with scenes
- **Keyboard Shortcuts**:
  - `1-4` - Run predefined tests
  - `b` - Toggle background color
  - `c` - Switch between circle/segment mode
  - `v` - Toggle verbose output
  - `q` - Quit application

### Exercise Navigation
Each exercise can be run independently. Look for the `main` method in each exercise class to run specific scenarios.

## Educational Purpose

This project is designed for computer graphics education, covering:
- **Rasterization Algorithms** - Line and circle drawing
- **Matrix Mathematics** - 2D/3D transformations
- **Animation Principles** - Frame-based animation systems
- **Scene Graph Architecture** - Hierarchical 3D scene management
- **Interactive Graphics** - Real-time user interaction

## Dependencies

- `org.jogamp.jogl:jogl-all-main:2.3.2` - OpenGL bindings
- `org.jogamp.gluegen:gluegen-rt-main:2.3.2` - Native code generation
