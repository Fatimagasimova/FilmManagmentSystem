package az.fatia.filmmanagmentsystem.search;

import az.fatia.filmmanagmentsystem.entity.Film;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.apache.commons.lang3.ObjectUtils;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class SearchSpecification implements Specification<Film> {

    private List<SearchCriteria> criteriaList = new ArrayList<>();

    public void search(SearchFilter filter) {
        if (!ObjectUtils.isEmpty(filter.getTitle())) {
            add(new SearchCriteria<>("title", filter.getTitle(), SearchOperation.MATCH_START));
        }

        if (!ObjectUtils.isEmpty(filter.getDescription())) {
            add(new SearchCriteria<>("description", filter.getDescription(), SearchOperation.MATCH_START));
        }

        if (!ObjectUtils.isEmpty(filter.getFromReleaseYear()) && !ObjectUtils.isEmpty(filter.getToReleaseYear())) {
            add(new SearchCriteria<>("releaseYear", filter.getFromReleaseYear(), filter.getToReleaseYear(), SearchOperation.BETWEEN));
        }

        if (!ObjectUtils.isEmpty(filter.getFromDuration()) && !ObjectUtils.isEmpty(filter.getToDuration())) {
            add(new SearchCriteria<>("duration", filter.getFromDuration(), filter.getToDuration(), SearchOperation.BETWEEN));
        }

        if (!ObjectUtils.isEmpty(filter.getLanguage())) {
            add(new SearchCriteria<>("language", filter.getLanguage(), SearchOperation.EQUAL));
        }

        if (!ObjectUtils.isEmpty(filter.getImdbId())) {
            add(new SearchCriteria<>("imdbId", filter.getImdbId(), SearchOperation.EQUAL));
        }

        if (!ObjectUtils.isEmpty(filter.getGenre())) {
            add(new SearchCriteria<>("genre", filter.getGenre(), SearchOperation.EQUAL));
        }


    }

    @Override
    public @Nullable Predicate toPredicate(Root<Film> root,
                                           CriteriaQuery<?> query,
                                           CriteriaBuilder builder) {

        List<Predicate> predicates = new ArrayList<>();

        for (SearchCriteria criteria : criteriaList) {
            if (criteria.getSearchOperation().equals(SearchOperation.EQUAL)) {
                predicates.add(builder.equal(root.get(criteria.getKey()), criteria.getValue1()));
            } else if (criteria.getSearchOperation().equals(SearchOperation.MATCH_START)) {
                predicates.add(builder.like(builder.lower(root.get(criteria.getKey())),
                        criteria.getValue1().toString().toLowerCase() + "%"));
            } else if (criteria.getSearchOperation().equals(SearchOperation.MATCH)) {
                predicates.add(builder.like(builder.lower(root.get(criteria.getKey())),
                        "%" + criteria.getValue1().toString().toLowerCase() + "%"));
            } else if (criteria.getSearchOperation().equals(SearchOperation.BETWEEN)) {
                predicates.add(builder.between(root.get(criteria.getKey()),
                        (Integer) criteria.getValue1(), (Integer) criteria.getValue2()));
            }
        }

        return builder.and(predicates.toArray(new Predicate[0]));
    }

    public void add(SearchCriteria searchCriteria) {
        criteriaList.add(searchCriteria);
    }
}
