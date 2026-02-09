package com.puzzle.sudoku_application.game.state;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import com.puzzle.sudoku_application.game.state.remaining.NumberOfRemainingState;

import lombok.Getter;

@Getter
public class SudokuStateViewModel extends ViewModel {
    private SudokuState sudokuState;
    private final MutableLiveData<Integer> numberOfChances = new MutableLiveData<>();
    private final MutableLiveData<NumberOfRemainingState> numberOfRemaining = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isReadyHint = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isPossibleHint = new MutableLiveData<>();


    public SudokuState getSudokuState() {
        if (sudokuState == null) {
            sudokuState = SudokuState.builder()
                    .numberOfChances(3)
                    .numberOfRemainingState(new NumberOfRemainingState(9,9,9,9,9,9,9,9,9))
                    .isReadyHint(true)
                    .build();
            numberOfChances.setValue(sudokuState.getNumberOfChances());
            numberOfRemaining.setValue(sudokuState.getNumberOfRemainingState());
            isReadyHint.setValue(sudokuState.isReadyHint());
            isPossibleHint.setValue(true);
        }
        return sudokuState;
    }


    public LiveData<Integer> getNumberOfChances() {
        return numberOfChances;
    }

    public void setNumberOfChances(int number){
        if(sudokuState != null){
            sudokuState.setNumberOfChances(number);
            numberOfChances.setValue(number);
        }
    }

    public LiveData<Integer> getRemainingNumber1() {
        return Transformations.map(numberOfRemaining, NumberOfRemainingState::getRemainingNumber1);
    }

    public LiveData<Integer> getRemainingNumber2() {
        return Transformations.map(numberOfRemaining, NumberOfRemainingState::getRemainingNumber2);
    }

    public LiveData<Integer> getRemainingNumber3() {
        return Transformations.map(numberOfRemaining, NumberOfRemainingState::getRemainingNumber3);
    }

    public LiveData<Integer> getRemainingNumber4() {
        return Transformations.map(numberOfRemaining, NumberOfRemainingState::getRemainingNumber4);
    }

    public LiveData<Integer> getRemainingNumber5() {
        return Transformations.map(numberOfRemaining, NumberOfRemainingState::getRemainingNumber5);
    }

    public LiveData<Integer> getRemainingNumber6() {
        return Transformations.map(numberOfRemaining, NumberOfRemainingState::getRemainingNumber6);
    }

    public LiveData<Integer> getRemainingNumber7() {
        return Transformations.map(numberOfRemaining, NumberOfRemainingState::getRemainingNumber7);
    }

    public LiveData<Integer> getRemainingNumber8() {
        return Transformations.map(numberOfRemaining, NumberOfRemainingState::getRemainingNumber8);
    }

    public LiveData<Integer> getRemainingNumber9() {
        return Transformations.map(numberOfRemaining, NumberOfRemainingState::getRemainingNumber9);
    }

    public void increaseRemainingNumber(int value){
        if(sudokuState!= null){
            sudokuState.getNumberOfRemainingState().increaseNumberOfRemaining(value);
            numberOfRemaining.setValue(sudokuState.getNumberOfRemainingState());
        }
    }

    public void decreaseRemainingNumber(int value){
        if(sudokuState!= null){
            sudokuState.getNumberOfRemainingState().decreaseNumberOfRemaining(value);
            numberOfRemaining.setValue(sudokuState.getNumberOfRemainingState());

        }
    }

    public void decreaseNumberOfChances() {
        if (sudokuState != null) {
            sudokuState.decreaseNumberOfLives();
            numberOfChances.setValue(sudokuState.getNumberOfChances());
        }
    }

    public void increaseNumberOfChances() {
        if (sudokuState != null) {
            sudokuState.increaseNumberOfChance();
            numberOfChances.setValue(sudokuState.getNumberOfChances());
        }
    }

    public void setReadyHint(boolean isAvailable){
        if(sudokuState != null){
            sudokuState.setReadyHint(isAvailable);
            isReadyHint.setValue(sudokuState.isReadyHint());
        }
    }

    public void setIsPossibleHint(boolean isClicked){
            isPossibleHint.setValue(isClicked);
    }

}
