package org.skypro.skyshop.search;

import org.skypro.skyshop.exceptions.BestResultNotFound;

public class SearchEngine {
    private final Searchable[] searchables;

    public SearchEngine(int iSize) {
        searchables = new Searchable[iSize];
    }

    public void add(Searchable searchable) {
        for (int i = 0; i < searchables.length; i++) {
            if (searchables[i] == null) {
                searchables[i] = searchable;
                break;
            }
        }
    }

    public Searchable[] search(String searchTerm) {
        Searchable[] elements = new Searchable[5];
        int iElements = 0;

        for (Searchable searchable : searchables) {
            if (searchable != null && searchable.getSearchTerm().toLowerCase().contains(searchTerm.toLowerCase())) {
                elements[iElements] = searchable;
                iElements++;

                if (iElements == 5) {
                    break;
                }
            }
        }
        return elements;
    }

    public Searchable getMostEqualElement(String search) throws BestResultNotFound {
        Searchable mostEqualElement = null;
        int iMaxCount = 0;

        for (Searchable searchable : searchables) {
            if (searchable == null) {
                throw new BestResultNotFound(search);
            }

            String iSearch = searchable.getSearchTerm();

            int iCount = 0;
            int index = 0;
            int indexSubstring = iSearch.indexOf(search, index);

            while (indexSubstring != -1) {
                iCount++;
                index = indexSubstring + search.length();
                indexSubstring = iSearch.indexOf(search, index);
            }

            if (iCount > iMaxCount) {
                iMaxCount = iCount;
                mostEqualElement = searchable;
            }
        }
        if (mostEqualElement == null) {
            throw new BestResultNotFound(search);
        }
        return mostEqualElement;
    }
}
