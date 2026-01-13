package scripturesCRUD;

public class Bible {
    public int chapter;
    public int verse;
    public String text;

    public Bible(){}

    public Bible(int chapter, int verse, String text) {
        this.chapter = chapter;
        this.verse = verse;
        this.text = text;
    }

    public int getChapter() {
        return chapter;
    }

    public void setChapter(int chapter) {
        this.chapter = chapter;
    }

    public int getVerse() {
        return verse;
    }

    public void setVerse(int verse) {
        this.verse = verse;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
