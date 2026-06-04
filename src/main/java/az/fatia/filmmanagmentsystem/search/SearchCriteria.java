package az.fatia.filmmanagmentsystem.search;


import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SearchCriteria<E1, E2> {

    private String key;
    private E1 value1;
    private E2 value2;
    private SearchOperation searchOperation;

    public SearchCriteria(String key, E1 value1, SearchOperation searchOperation) {
        this.key = key;
        this.value1 = value1;
        this.searchOperation = searchOperation;
    }
//    private SearchOperation searchOperation1;

//    private SearchOperation searchOperation2;


//    public SearchCriteria(String key, E1 value1, E2 value2, SearchOperation searchOperation1) {
//        this.key = key;
//        this.value1 = value1;
//        this.value2 = value2;
//        this.searchOperation1 = searchOperation1;
//    }
//
//    public SearchCriteria(String key, E1 value1, SearchOperation searchOperation1, SearchOperation searchOperation2) {
//        this.key = key;
//        this.value1 = value1;
//        this.searchOperation1 = searchOperation1;
//        this.searchOperation2 = searchOperation2;
//    }
}
