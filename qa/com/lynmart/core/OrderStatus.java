package com.lynmart.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Order statuses. The stored values are the Vietnamese labels the old app already wrote, so existing rows
 * stay valid. Transitions are now restricted (the old admin screen allowed any change, e.g. reopening a
 * cancelled order without taking the stock back).
 */
public enum OrderStatus {
    PENDING("Chờ xác nhận"),
    DELIVERING("Đang giao"),
    DELIVERED("Đã giao"),
    CANCELLED("Đã hủy");

    private final String label;

    OrderStatus(String label) { this.label = label; }

    public String label() { return label; }

    public static OrderStatus fromLabel(String label) {
        for (OrderStatus s : values()) if (s.label.equals(label)) return s;
        throw new BusinessException("UNKNOWN_STATUS", "Trạng thái không hợp lệ: " + label);
    }

    public List<OrderStatus> nextAllowed() {
        List<OrderStatus> list = new ArrayList<OrderStatus>();
        switch (this) {
            case PENDING: list.add(DELIVERING); list.add(CANCELLED); break;
            case DELIVERING: list.add(DELIVERED); list.add(CANCELLED); break;
            default: break;
        }
        return Collections.unmodifiableList(list);
    }

    public boolean canMoveTo(OrderStatus next) { return next == this || nextAllowed().contains(next); }

    /** Labels for a status picker: the current status first, then the allowed next ones. */
    public List<String> pickerLabels() {
        List<String> list = new ArrayList<String>();
        list.add(label);
        for (OrderStatus s : nextAllowed()) list.add(s.label);
        return list;
    }

    public static String sqlCheckList() {
        StringBuilder sb = new StringBuilder();
        for (OrderStatus s : values()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append('\'').append(s.label).append('\'');
        }
        return sb.toString();
    }
}
