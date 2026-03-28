# Padel Score Tracker for Samsung Watch (Wear OS)

A Wear OS application designed to track padel match scores on Samsung smartwatches. Optimized for outdoor use with high-contrast display colors for maximum visibility under direct sunlight.

## Features

- **Two Game Modes:**
  - **Best of 4**: Single game with 4 sets using traditional scoring (0, 15, 30, 40, AD)
  - **Full Sets**: Play 1-5 sets, each consisting of 6 games with automatic tie-breaks at 6-6

- **Traditional Scoring**: Proper padel/tennis scoring system with deuce and advantage
- **Serve Indicator**: Visual cross indicator showing which player should serve
- **High Contrast Theme**: Bright neon colors on pure black background for outdoor visibility
- **Touch Interface**: Large, easy-to-tap score buttons

## How to Use

### Starting a Match

1. Launch the app on your Samsung Watch
2. Select your preferred game mode:
   - **"Best of 4"**: Quick match format (first to 4 sets wins)
   - **"Sets of 6"**: Traditional format (select number of sets: 1-5)
3. Tap **"Start Match"** to begin

### During the Match

#### Scoring Points
- Tap on **"Us"** (green, left side) when your team scores
- Tap on **"Them"** (yellow, right side) when the opposing team scores

#### Reading the Score
- **Large numbers**: Current points in the game (0, 15, 30, 40, AD)
- **Small numbers below**: Games won in the current set
- **"S x-x"**: Sets won (only in Full Sets mode)
- **"M4"**: Best of 4 mode indicator
- **"TIE-BREAK"**: Appears when in tie-break (first to 7, win by 2)

#### Serve Indicator
The white cross with a green dot shows who should serve:
- **Bottom right**: Your team serves from the right
- **Bottom left**: Your team serves from the left
- **Top left**: Opposing team serves from the left
- **Top right**: Opposing team serves from the right

The indicator alternates horizontally after each point and switches sides vertically after each game.

### Ending a Match

When a team wins the match:
1. A **"Match finished!"** message appears
2. Final score is displayed
3. Tap **"New Match"** to return to configuration and start a new game

### Undo Points

Press the **back button** on your watch to undo the last point scored.

## Technical Details

- **Platform**: Wear OS (Samsung Galaxy Watch compatible)
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose for Wear OS
- **Min SDK**: API level compatible with modern Samsung watches

## Color Scheme

Designed for maximum visibility in bright sunlight:
- **Background**: Pure black (#000000)
- **"Us" team**: Bright green (#00FF00)
- **"Them" team**: Bright yellow (#FFFF00)
- **Highlights**: Cyan (#00FFFF)
- **Text**: White (#FFFFFF)

## Game Rules

### Best of 4 Mode
- Single set with 4 games
- Each game uses traditional scoring (0, 15, 30, 40)
- Must win by 2 points (deuce/advantage)
- First team to win 4 games wins the match

### Full Sets Mode
- Play multiple sets (1-5)
- Each set consists of 6 games
- Each game uses traditional scoring
- Tie-break at 6-6 (first to 7, win by 2)
- Win the majority of sets to win the match

## Building the App

1. Open the project in Android Studio
2. Connect your Samsung Watch or start a Wear OS emulator
3. Build and run the application

## License

This project is open source.
