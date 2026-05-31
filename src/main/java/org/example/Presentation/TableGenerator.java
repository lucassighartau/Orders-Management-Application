package org.example.Presentation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.lang.reflect.Field;
import java.util.List;

/**
 * Utility class used to generate JTable components dynamically.
 * It uses reflection to extract fields and values from objects.
 */
public class TableGenerator {

    /**
     * Creates a JTable based on a list of objects.
     * Column names and values are extracted automatically using reflection.
     *
     * @param objects list of objects to display
     * @param <T> type of objects in the list
     * @return a JTable containing the data, or an empty table if list is null/empty
     */
    public static <T> JTable createTable(List<T> objects) {

        if (objects == null || objects.isEmpty()) {
            return new JTable();
        }

        Class<?> type = objects.get(0).getClass();
        Field[] fields = type.getDeclaredFields();

        String[] columnNames = new String[fields.length];

        for (int i = 0; i < fields.length; i++) {
            fields[i].setAccessible(true);
            columnNames[i] = fields[i].getName();
        }

        Object[][] data = new Object[objects.size()][fields.length];

        try {
            for (int i = 0; i < objects.size(); i++) {
                T obj = objects.get(i);

                for (int j = 0; j < fields.length; j++) {
                    fields[j].setAccessible(true);
                    data[i][j] = fields[j].get(obj);
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }

        return new JTable(new DefaultTableModel(data, columnNames));
    }
}