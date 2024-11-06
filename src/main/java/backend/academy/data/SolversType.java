package backend.academy.data;

import backend.academy.data.api.NumberedOption;

public enum SolversType implements NumberedOption {
    A_STAR(1), BFS(2);

    private final int optionNumber;

    SolversType(int optionNumber) {
        this.optionNumber = optionNumber;
    }

    @Override
    public int getOptionNumber() {
        return optionNumber;
    }
}
