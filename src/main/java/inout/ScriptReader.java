package inout;

import fpinjava.Result;
import list.List;
import tuple.Tuple;

public  final  class ScriptReader implements Input {
        private final List<String> commands;
        public ScriptReader(List<String> commands) {
            this.commands = commands;
        }
        public ScriptReader(String... commands) {
            super();
            this.commands = List.list(commands);
        }
        public Result<Tuple<String, Input>> readLine() {
            return commands.isEmpty()
                    ? Result.empty()
                    : Result.success(new Tuple<>(commands.head(), new ScriptReader(commands.tail())));
        }

        public Result<Tuple<Integer, Input>> readInt(){
        return readLine().flatMap(t ->
                Input.readIntMaybe(t.fst).map(n ->
                        new Tuple<>(n, t.snd)
                )
        );
    }
        @Override
        public void shutdownInput() {
        }
    }

