import org.junit.jupiter.api.Test;
import pl.mrblablak.FileCabinet;
import pl.mrblablak.Folder;
import pl.mrblablak.MultiFolder;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileCabinetTest {
//could also be tested with records
    static class TestFolder implements Folder {
        private final String name;
        private final String size;

        TestFolder(String name, String size) {
            this.name = name;
            this.size = size;
        }

        @Override
        public String getName() {
            return name;
        }

        @Override
        public String getSize() {
            return size;
        }
    }

    static class TestMultiFolder extends TestFolder implements MultiFolder {
        private final List<Folder> folders;

        TestMultiFolder(String name, String size, List<Folder> folders) {
            super(name, size);
            this.folders = folders;
        }

        @Override
        public List<Folder> getFolders() {
            return folders;
        }
    }

    @Test
    void testCountAndFind() {
        Folder folder1 = new TestFolder("Documents", "SMALL");
        Folder folder2 = new TestFolder("Downloads", "MEDIUM");
        Folder folder3 = new TestFolder("Images", "LARGE");
        MultiFolder multifolder = new TestMultiFolder
                ("My Computer", "LARGE", new ArrayList<>(List.of(folder1, folder2)));

        FileCabinet fileCabinet = new FileCabinet(List.of(multifolder,folder3));

        assertEquals(4, fileCabinet.count(),
                "Assertion 1 Failed: Initial count must be 4.");
        assertTrue(fileCabinet.findFolderByName("Images").isPresent(),
                "Assertion 2 Failed: Should find folder 'Images'.");
        assertTrue(fileCabinet.findFolderByName("My Computer").isPresent(),
                "Assertion 3 Failed: Should find folder 'My Computer'.");
        assertEquals(2, fileCabinet.findFoldersBySize("LARGE").size(),
                "Assertion 4 Failed: Should find 2 folders of 'LARGE' size.");

        multifolder.getFolders().add(new TestFolder("Music", "SMALL"));

        assertEquals(5, fileCabinet.count(),
                "Assertion 5 Failed: Count should be 5 after adding 'Music'.");
    }
}
