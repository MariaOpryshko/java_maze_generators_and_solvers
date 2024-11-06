package backend.academy.data;

import backend.academy.data.api.NumberedOption;

public enum GeneratorsType implements NumberedOption {
    PRIM(1), KRUSKAL(2);

    private final int optionNumber;

    GeneratorsType(int optionNumber) {
        this.optionNumber = optionNumber;
    }

    @Override
    public int getOptionNumber() {
        return optionNumber;
    }
}
