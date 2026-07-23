package com.clickhouse.r2dbc.spring.webflux.sample.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

public class ClickStats {

    private String domain;

    private String path;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate cdate;

    private long count;

    public ClickStats(String domain, String path, LocalDate date, long count) {
        this.domain = domain;
        this.path = path;
        this.cdate = date;
        this.count = count;
    }

    public String getDomain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDomain(String domain) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPath(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCount(long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LocalDate getCdate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCdate(LocalDate cdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
