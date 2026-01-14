package scripturesCRUD;

public interface ICRUD {
        public int add(String book, int chapter, int verse, String text);
        public int update(Object obj);
        public int delete(Object obj);
}
