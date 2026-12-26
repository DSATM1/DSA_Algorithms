//package generics;
//
//public class BoxAndPair
//{
//    public static class Box<T>
//    {
//        private T value;
//
//        public Box(T value)
//        {
//            this.value = value;
//        }
//
//        public T get()
//        {
//            return value;
//        }
//
//        public void set(T value)
//        {
//            this.value = value;
//        }
//
//        @Override
//        public String toString()
//        {
//            return "Box{" + "value=" + value + '}';
//        }
//    }
//
//    public static class Pair<K, V>
//    {
//        private final K key;
//        private final V value;
//
//        public Pair(K key, V value)
//        {
//            this.key = key;
//            this.value = value;
//        }
//
//        public K getKey()
//        {
//            return key;
//        }
//
//        public V getValue()
//        {
//            return value;
//        }
//
//        @Override
//        public String toString()
//        {
//            return "Pair{" + "key=" + key + ", value=" + value + '}';
//        }
//    }
//
//    public static void main(String[] args)
//    {
//        Box<String> name = new Box<>("Java");
//        System.out.println(name.get());
//
//        Pair<Integer, String> student = new Pair<>(1, "Alice");
//        System.out.println(student.getKey() + " -> " + student.getValue());
//    }
//}
