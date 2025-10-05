package inout;

import list.List;

public final  class ScriptWriter implements Output{

    private final StringBuilder SB = new StringBuilder();

    @Override
    public void print(String s) {
        SB.append(s);
    }
    @Override
    public void printline(String s) {
        SB.append(s).append("\n");
    }

    public List<String> toList() {
        return List.list(SB.toString().split("\n"))
                .filter(s -> !s.isEmpty());
    }

    @Override
    public void shutdownOutput() {
    }
    @Override
    public String toString() {
        return SB.toString();
    }

}
