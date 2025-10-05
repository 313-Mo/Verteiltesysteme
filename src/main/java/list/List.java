package list;

import fpinjava.Result;
import fpinjava.Function;


public abstract class List<A> {

    public abstract Result<A> find(Function<A, Boolean> f);


    public abstract Result<A> headOption();


    @Override
    public boolean equals(Object o) {
        if (o instanceof List) {
            List<?> s = (List<?>) o;
            return isEqualTo((List<A>) s);
        }
        return false;
    }

    public abstract <B> List<B> flatMap(Function<A, List<B>> f);

    public abstract boolean elem2(A x);


    public abstract boolean all2(Function<A, Boolean> p);



    public abstract List<A> reverse();

    public abstract List<A> delete(A x);

    public abstract List<A> dropWhile(Function<A, Boolean> p);


    public abstract List<A> takeWhile(Function<A, Boolean> p);

    public abstract List<A> drop(int n);

    public abstract List<A> take(int n);
    public abstract A last();

    public abstract List<A> init();

    public abstract A finde(Function<A, Boolean> f);


    public abstract List<A> filter(Function<A, Boolean> f);

    public abstract <B> List<B> map(Function<A, B> f);

    public abstract boolean all(Function<A, Boolean> p);

    public abstract boolean any(Function<A, Boolean> p);


    public abstract int length();


    public abstract boolean elem(A x);

    public abstract A head();

    public abstract List<A> tail();

    public abstract boolean isEmpty();

    public abstract List<A> setHead(A h);

    public abstract boolean isEqualTo(List<A> xs);


    public final List<A> cons(A a) {
        return new Cons<>(a, this);
    }

    @SuppressWarnings("rawtypes")
    public static final List NIL = new Nil();

    private List() {
    }

    private static class Nil<A> extends List<A> {



        @Override
        public Result<A> find(Function<A, Boolean> f) {
            return Result.empty();
        }

        @Override
        public Result<A> headOption() {
            return Result.empty();
        }


        @Override
        public <B> List<B> flatMap(Function<A, List<B>> f) {
            return list();
        }


        @Override
        public boolean elem2(A x) {
            return false;
        }

        @Override
        public boolean all2(Function<A, Boolean> p) {
            return true;
        }


        @Override
        public List<A> reverse() {
            return list();
        }

        @Override
        public List<A> delete(A x) {
            return list();
        }

        @Override
        public List<A> dropWhile(Function<A, Boolean> p) {
            return list();
        }

        @Override
        public List<A> takeWhile(Function<A, Boolean> p) {
            return list();
        }

        @Override
        public List<A> drop(int n) {
            return list();
        }

        @Override
        public List<A> take(int n) {
            return list();
        }

        @Override
        public A last() {
            throw new IllegalStateException("last() called on empty list");
        }

        @Override
        public List<A> init() {
            throw new IllegalStateException("last() called on empty list");
        }

        @Override
        public A finde(Function<A, Boolean> f) {
            return null;
        }

        @Override
        public List<A> filter(Function<A, Boolean> f) {
            return list();
        }

        @Override
        public <B> List<B> map(Function<A, B> f) {
            return list();
        }


        @Override
        public boolean all(Function<A, Boolean> p) {
            return true;
        }

        @Override
        public boolean any(Function<A, Boolean> p) {
            return false;
        }

        @Override
        public String toString() {
            return "[]";
        }

        @Override
        public boolean elem(A x) {
            return false;
        }

        @Override
        public int length() {
            return 0;
        }


        private Nil() {
        }

        public A head() {
            throw new IllegalStateException("head called en empty list");
        }

        public List<A> tail() {
            throw new IllegalStateException("tail called en empty list");
        }

        public boolean isEmpty() {
            return true;
        }

        @Override
        public List<A> setHead(A h) {
            throw new RuntimeException("To be implemented");
        }

        @Override
        public boolean isEqualTo(List<A> xs) {

            return xs.isEmpty();
        }

    }

    private static class Cons<A> extends List<A> {





        @Override
        public Result<A> find(Function<A, Boolean> f) {
            return f.apply(head) ? Result.success(finde(f)) : tail.find(f);
        }

        public static void main(String[] args) {
            List<Integer> list = new Cons<>(1, new Cons<>(2, new Cons<>(3, new Nil<>())));
            System.out.println(list.headOption());

        }


        @Override
        public Result<A> headOption() {
            return Result.success(head);
        }


        @Override
        public <B> List<B> flatMap(Function<A, List<B>> f) {
            return foldr(h -> t -> append(f.apply(h), t), list(), this);
        }

        @Override
        public boolean elem2(A element) {
            Function<A, Boolean> suchen = x -> x.equals(element);
            return any(suchen);
        }


        @Override
        public boolean all2(Function<A, Boolean> p) {
            Function<A, Boolean> verneinung = x -> !p.apply(x);

            return !any(verneinung);
        }


        @Override
        public List<A> reverse() {
            return this.isEmpty() ? list()
                    : append(tail().reverse(), new Cons<>(head(), list()));
        }


        @Override
        public List<A> delete(A x) {
            return head().equals(x) ? tail()
                    : new Cons<>(head(), tail().delete(x));
        }

        @Override
        public List<A> dropWhile(Function<A, Boolean> p) {
            return this.isEmpty() ? list()
                    : p.apply(head()) ? tail().dropWhile(p)
                    : this;
        }


        @Override
        public List<A> takeWhile(Function<A, Boolean> p) {
            return this.isEmpty() ? list()
                    : p.apply(head()) ? new Cons<>(head(), tail().takeWhile(p))
                    : list();
        }


        @Override
        public List<A> drop(int n) {
            return (n <= 0) ? this
                    : n > this.length() ? new Nil<>()
                    : tail().drop(n - 1);
        }


        @Override
        public List<A> take(int n) {
            return (n <= 0) || this.isEmpty() ? new Nil<>()
                    : new Cons<>(head(), tail().take(n - 1));
        }

        @Override
        public A last() {
            return this.tail().isEmpty() ? this.head()
                    : this.tail().last();
        }

        @Override
        public List<A> init() {
            if (tail().isEmpty()) {
                return list();
            } else {
                return new Cons<>(head(), tail().init());
            }
        }



        @Override
        public A finde(Function<A, Boolean> f) {
            return foldr(x -> result -> f.apply(x) ? x : result, null);
        }

        @Override
        public List<A> filter(Function<A, Boolean> p) {
            return foldr(x -> xs -> p.apply(x) ? xs.cons(x) : xs, list(), this);
        }

        @Override
        public <B> List<B> map(Function<A, B> f) {
            return new Cons<>(f.apply(head()), tail().map(f));
        }



        @Override
        public boolean all(Function<A, Boolean> p) {
            Function<A, Function<Boolean, Boolean>> all = x -> acc -> p.apply(x) && acc;
            return foldr(all, true);
        }


        @Override
        public boolean any(Function<A, Boolean> p) {
            Function<A, Function<Boolean, Boolean>> any = x -> acc -> p.apply(x) || acc;
            return foldr(any, false);
        }


        @Override
        public String toString() {
            StringBuilder string = new StringBuilder();
            string.append("[");
            string.append(head);
            buildString(string, tail);
            string.append("]");
            return string.toString();
        }

        // linksfaltung
        private StringBuilder buildString(StringBuilder sb, List<A> list) {
            return list.isEmpty() ?
                    sb :
                    (sb.append(", ").append(list.head())).append(buildString(sb, list.tail()));
        }


        @Override
        public boolean elem(A x) {
            Function<A, Function<Boolean, Boolean>> vergleichen = a -> b -> a.equals(x) || b;

            return this.foldr(vergleichen, false);
        }

        @Override
        public int length() {
            return this.isEmpty() ? 0
                    : 1 + tail().length();
        }

        private final A head;
        private final List<A> tail;

        private Cons(A head, List<A> tail) {
            this.head = head;
            this.tail = tail;
        }

        public A head() {
            return head;
        }

        public List<A> tail() {
            return tail;
        }

        public boolean isEmpty() {
            return false;
        }

        @Override
        public List<A> setHead(A h) {
            if (isEmpty()) {
                throw new RuntimeException("To be implemented");
            }
            return new Cons<>(h, tail());
        }

        @Override
        public boolean isEqualTo(List<A> xs) {
            return xs.isEmpty() ? this.isEmpty() : !this.isEmpty() && this.head().equals(xs.head()) && this.tail().isEqualTo(xs.tail());
        }

    }


    @SuppressWarnings("unchecked")
    public static <A> List<A> list() {
        return NIL;
    }

    @SafeVarargs
    public static <A> List<A> list(A... a) {
        List<A> n = list();
        for (int i = a.length - 1; i >= 0; i--) {
            n = new Cons<>(a[i], n);
        }
        return n;
    }

    public <B> B foldr(Function<A, Function<B, B>> f, B s) {
        return this.isEmpty()
                ? s
                : f.apply(this.head()).apply(this.tail().foldr(f, s));
    }

    public static <A, B> B foldr(Function<A, Function<B, B>> f, B s, List<A> list) {
        return list.isEmpty()
                ? s
                : f.apply(list.head()).apply(foldr(f, s, list.tail()));
    }

    public <B> B foldl(B acc, Function<B, Function<A, B>> f) {
        return this.isEmpty()
                ? acc
                : this.tail().foldl(f.apply(acc).apply(this.head()), f);
    }

    public static <A, B> B foldl(Function<B, Function<A, B>> f, B s, List<A> xs) {
        return
                xs.isEmpty() ? s
                        : foldl(f, f.apply(s).apply(xs.head()), xs.tail());
    }

    public static List<Integer> range(int start, int end) {
        return (start > end) ? list()
                : new Cons<Integer>(start, range(start + 1, end));
    }

    public static List<String> words(String s) {
        final String[] arr = s.split("\\s+");

        return wordsIndex(arr, 0);
    }

    private static List<String> wordsIndex(String[] arr, int index) {
        return (index >= arr.length) ? list()
                : new Cons<String>(arr[index], wordsIndex(arr, index + 1));
    }

    public static <A extends Comparable<A>> A minimum(List<A> list) {
        if (list.isEmpty()) {
            throw new IllegalStateException("minimum called on empty list");
        }
        return list.foldr((x) -> ac -> x.compareTo(ac) < 0 ? x : ac, list.head());
    }


    public static <A extends Comparable<A>> A maximum(List<A> list) {
        if (list.isEmpty()) {
            throw new IllegalStateException("maximum called on empty list");
        }
        return list.foldr((x) -> ac -> x.compareTo(ac) > 0 ? x : ac, list.head());
    }


    public static boolean or(List<Boolean> list) {
        return foldr(x -> acc -> x || acc, false, list);
    }


    public static boolean and(List<Boolean> list) {
        return foldr(x -> acc -> x && acc, true, list);
    }

    public static int euler1(int n) {
        List<Integer> zahlen = range(1, n);
        Function<Integer, Boolean> filterfunktion = x -> x % 3 == 0 || x % 5 == 0;
        List<Integer> vielfache = zahlen.filter(filterfunktion);
        return sum(vielfache);
    }

    public static <A> List<A> concat(List<List<A>> list) {
        return list.isEmpty() ? list() : append(list.head(), concat(list.tail()));
    }


    public static <A> List<A> append(List<A> xs, List<A> ys) {
        return foldr(x -> l -> l.cons(x), ys, xs);
    }


    public static Integer sum(List<Integer> list) {
        return list.isEmpty() ? 0
                : list.head() + sum(list.tail());
    }

    public static Double prod(List<Double> list) {
        return list.isEmpty() ? 1
                : list.head() * prod(list.tail());
    }




}