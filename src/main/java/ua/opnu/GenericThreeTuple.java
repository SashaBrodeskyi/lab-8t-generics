package ua.opnu;

public class GenericThreeTuple<T, V, S> {
    public final GenericTwoTuple<T, V> baseTuple;
    public final S three;


    public GenericThreeTuple(T first, V second, S third) {
        this.baseTuple = new GenericTwoTuple<>(first, second);
        this.three = third;
    }

    @Override
    public String toString() {
        return "(" + baseTuple.first + "," + baseTuple.second + "," + three + ')';
    }
}
