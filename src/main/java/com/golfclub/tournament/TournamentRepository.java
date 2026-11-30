package com.golfclub.tournament;

import org.springframework.data.repository.CrudRepository;
import java.time.LocalDate;
import java.util.List;

public interface TournamentRepository extends CrudRepository<Tournament, Long> {

    List<Tournament> findByStartDate(LocalDate startDate);

    List<Tournament> findByLocationContainingIgnoreCase(String location);
}