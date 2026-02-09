package com.puzzle.sudoku_application.game.state;

import com.puzzle.sudoku_application.game.state.remaining.NumberOfRemainingState;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SudokuState {
    private long elapsedTime;

    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private int[][] fullSudokuBoard;
    private int numberOfChances;
    private NumberOfRemainingState numberOfRemainingState;
    private boolean isReadyHint;

    public void decreaseNumberOfLives() {
        if (numberOfChances > 0) {
            numberOfChances--;
        }
    }

    public void increaseNumberOfChance() {
        if (numberOfChances < 3) {
            numberOfChances++;
        }
    }


}
