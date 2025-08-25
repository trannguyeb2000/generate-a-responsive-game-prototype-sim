import kotlin.random.Random

// Game Constants
const val GAME_WIDTH = 800
const val GAME_HEIGHT = 600
const val GRID_SIZE = 20

// Game State
var score = 0
var level = 1
var gridSize = GRID_SIZE
var gameBoard = Array(gridSize) { Array(gridSize) { 0 } }
var playerPosition = Pair(0, 0)
var playerDirection = Pair(0, 1)
var obstacles = mutableListOf<Pair<Int, Int>>()

// Game Mechanics
fun generateObstacles() {
    for (i in 0 until gridSize) {
        for (j in 0 until gridSize) {
            if (Random.nextInt(100) < 20) {
                obstacles.add(Pair(i, j))
            }
        }
    }
}

fun movePlayer(direction: Pair<Int, Int>) {
    val newX = playerPosition.first + direction.first
    val newY = playerPosition.second + direction.second
    if (newX >= 0 && newX < gridSize && newY >= 0 && newY < gridSize) {
        playerPosition = Pair(newX, newY)
    }
}

fun checkCollision() {
    if (obstacles.contains(playerPosition)) {
        score -= 10
        level -= 1
        gridSize -= 5
        gameBoard = Array(gridSize) { Array(gridSize) { 0 } }
        obstacles.clear()
        generateObstacles()
    }
}

fun updateScore() {
    score += 1
}

// Game Loop
fun gameLoop() {
    while (true) {
        // Handle User Input
        val direction = when (System.console().readLine("Enter direction (W/A/S/D): ")) {
            "W" -> Pair(-1, 0)
            "A" -> Pair(0, -1)
            "S" -> Pair(1, 0)
            "D" -> Pair(0, 1)
            else -> Pair(0, 0)
        }
        movePlayer(direction)

        // Check Collision
        checkCollision()

        // Update Score
        updateScore()

        // Print Game State
        println("Score: $score, Level: $level, Grid Size: $gridSize")
        println("Player Position: $playerPosition")
        println("Obstacles: $obstacles")
        println()
    }
}

// Main Function
fun main() {
    generateObstacles()
    gameLoop()
}