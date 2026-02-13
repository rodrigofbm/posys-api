package br.com.posys.api.domain.insights.filter;

import java.time.OffsetDateTime;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

public class DailySaleFilter {
    private Long raffleId;

    @DateTimeFormat(iso = ISO.DATE_TIME)
    private OffsetDateTime createdAtStart;

    @DateTimeFormat(iso = ISO.DATE_TIME)
    private OffsetDateTime createdAtEnd;

    public Long getRaffleId() {
        return raffleId;
    }

    public void setRaffleId(Long raffleId) {
        this.raffleId = raffleId;
    }

    public OffsetDateTime getCreatedAtStart() {
        return createdAtStart;
    }

    public void setCreatedAtStart(OffsetDateTime createdAtStart) {
        this.createdAtStart = createdAtStart;
    }

    public OffsetDateTime getCreatedAtEnd() {
        return createdAtEnd;
    }

    public void setCreatedAtEnd(OffsetDateTime createdAtEnd) {
        this.createdAtEnd = createdAtEnd;
    }

    
}
