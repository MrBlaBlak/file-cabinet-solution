package pl.mrblablak;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Design decision:
 *
 * <p>I decided to perform {@link #flattenFolders(List)} inside each method
 * ({@link #findFolderByName(String)}, {@link #findFoldersBySize(String)}, {@link #count()} instead
 * of doing it once in the constructor.
 *
 * <p>The main reason is that the {@code folders} list is mutable. If new {@link Folder} or
 * {@link MultiFolder} are added after the {@link FileCabinet} is created, performing flattening
 * only once in the constructor would lead to stale data: the internal flattened list would no
 * longer reflect the actual structure.
 *
 * <p>By running {@link #flattenFolders(List)} on demand, I ensure that each method always works
 * with the current state of the hierarchy, even if it has changed since construction.
 */
public class FileCabinet implements Cabinet {
    private List<Folder> folders;

    public FileCabinet(List<Folder> folders) {
        this.folders = folders;
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return flattenFolders(folders).stream()
                .filter(f -> f.getName().equals(name))
                .findAny();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {

        return flattenFolders(folders).stream()
                .filter(f -> f.getSize().equals(size))
                .toList();
    }

    @Override
    public int count() {
        return flattenFolders(folders).size();
    }

    private List<Folder> flattenFolders(List<Folder> folders) {
        List<Folder> flattenedFolders = new ArrayList<>();
        folders.forEach(f -> {
            flattenedFolders.add(f);
            if (f instanceof MultiFolder) {
                flattenedFolders.addAll(flattenFolders(((MultiFolder) f).getFolders()));
            }
        });
        return flattenedFolders;
    }
}
