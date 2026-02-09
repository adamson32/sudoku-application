package com.puzzle.sudoku_application.game.state;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import android.os.Handler;
import android.os.Looper;

import com.puzzle.sudoku_application.game.state.remaining.NumberOfRemainingState;

import org.junit.Before;
import org.junit.Test;

public class SudokuStateViewModelTest {
    private SudokuStateViewModel viewModel;

    @Before
    public void setUp() {
        viewModel = new SudokuStateViewModel();
    }

    private void runOnMainThread(Runnable task) {
        new Handler(Looper.getMainLooper()).post(task);
    }


    @Test
    public void increaseRemainingNumber() {
        NumberOfRemainingState initialState = new NumberOfRemainingState(5, 3, 7, 2, 4, 6, 8, 1, 9);

        runOnMainThread(()->{
            viewModel.getNumberOfRemaining().setValue(initialState);
            viewModel.increaseRemainingNumber(1);
            viewModel.increaseRemainingNumber(9);
            NumberOfRemainingState updatedState = viewModel.getNumberOfRemaining().getValue();
            assertNotNull(updatedState);
            assertEquals(6, updatedState.getRemainingNumber1());
            assertEquals(9, updatedState.getRemainingNumber9());
            assertEquals(4, updatedState.getRemainingNumber5());
            assertNotEquals(6,updatedState.getRemainingNumber2());
        });
    }

    @Test
    public void decreaseRemainingNumber() {
        NumberOfRemainingState numberState = new NumberOfRemainingState(8, 3, 7, 2, 9, 6, 8, 1, 9);
        runOnMainThread(()->{
            viewModel.getNumberOfRemaining().setValue(numberState);
            viewModel.decreaseRemainingNumber(1);
            viewModel.decreaseRemainingNumber(8);
            viewModel.decreaseRemainingNumber(8);
            NumberOfRemainingState updatedState = viewModel.getNumberOfRemaining().getValue();
            assertNotNull(updatedState);
            assertEquals(4, updatedState.getRemainingNumber1());
            assertEquals(0, updatedState.getRemainingNumber8());
            assertEquals(9, updatedState.getRemainingNumber5());
            assertNotEquals(6,updatedState.getRemainingNumber2());
        });

    }
}