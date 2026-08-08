package structural;

import java.util.ArrayList;
import java.util.List;

public class Composite {
    interface FileSystemComponent {
        void showDetails(String indent);
    }

    // Leaf
    static class FileLeaf implements FileSystemComponent {
        private final String name;
        private final int sizeKb;

        public FileLeaf(String name, int sizeKb) {
            this.name = name;
            this.sizeKb = sizeKb;
        }

        @Override
        public void showDetails(String indent) {
            System.out.println(indent + "File: " + name + " (" + sizeKb + "KB)");
        }
    }

    // Composite
    static class Folder implements FileSystemComponent {
        private final String name;
        private final List<FileSystemComponent> children = new ArrayList<>();

        public Folder(String name) {
            this.name = name;
        }

        public void add(FileSystemComponent component) {
            children.add(component);
        }

        @Override
        public void showDetails(String indent) {
            System.out.println(indent + "Folder: " + name);
            for (FileSystemComponent child : children) {
                child.showDetails(indent + "  ");
            }
        }
    }

    public static void main(String[] args) {
        Folder root = new Folder("root");
        Folder docs = new Folder("documents");
        Folder pics = new Folder("pictures");

        docs.add(new FileLeaf("resume.pdf", 200));
        docs.add(new FileLeaf("notes.txt", 5));

        pics.add(new FileLeaf("vacation.jpg", 1500));

        root.add(docs);
        root.add(pics);
        root.add(new FileLeaf("readme.md", 3));

        root.showDetails("");
    }
}
