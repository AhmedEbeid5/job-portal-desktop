package com.jobportal.desktop.dto;

import java.util.List;

public class SortDto {
    private boolean empty;
    private boolean sorted;
    private boolean unsorted;
    private List<SortOrderDto> orders;

    public SortDto() {
    }

    public SortDto(boolean empty, boolean sorted, boolean unsorted, List<SortOrderDto> orders) {
        this.empty = empty;
        this.sorted = sorted;
        this.unsorted = unsorted;
        this.orders = orders;
    }

    public boolean isEmpty() {
        return empty;
    }

    public void setEmpty(boolean empty) {
        this.empty = empty;
    }

    public boolean isSorted() {
        return sorted;
    }

    public void setSorted(boolean sorted) {
        this.sorted = sorted;
    }

    public boolean isUnsorted() {
        return unsorted;
    }

    public void setUnsorted(boolean unsorted) {
        this.unsorted = unsorted;
    }

    public List<SortOrderDto> getOrders() {
        return orders;
    }

    public void setOrders(List<SortOrderDto> orders) {
        this.orders = orders;
    }
}
