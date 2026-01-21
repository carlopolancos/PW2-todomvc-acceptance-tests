package com.carlopolancos.playwright.fixtures;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.apache.commons.lang3.StringUtils;

import java.util.Collections;
import java.util.List;

import static com.microsoft.playwright.options.AriaRole.*;
import static java.lang.System.in;

public class TodoMvcAppPage {

    private final Page page;
    private final String baseUrl;
    private final Locator todoItems;
    private final Locator todoField;

    public TodoMvcAppPage (Page page) {
        this.page = page;
        baseUrl = (StringUtils.isEmpty(System.getenv("APP_HOST_URL"))) ? "http://localhost:8080" : System.getenv("APP_HOST_URL");
        todoItems = page.getByTestId("todo-item-label");
        todoField = page.getByTestId("text-input");
    }

    public void open() { page.navigate(baseUrl); }

    public List<String> todoItemsDisplayed() {
        return todoItems.allTextContents();
    }

    public Locator todoField() {
        return todoField;
    }

    public void addTodoItem(String todoTask) {
        todoField.fill(todoTask);
        page.keyboard().press("Enter");
    }

    public void addTodoItems(String... todoTasks) {
        for (String todoTask : todoTasks){
            addTodoItem(todoTask);
        }
    }

    public void deleteItem(String todoTask) {
//        page.getByText(todoTask).hover();
//        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("×")).click();

        Locator todoRow = todoRow(todoTask);
        todoRow.hover();
        todoRow.getByTestId("todo-item-button").click();
    }

    public Locator todoRow(String todoTask){
        return page.getByTestId("todo-item").filter(new Locator.FilterOptions().setHasText(todoTask));
    }

    public void completeItem(String todoTask) {
        todoRow(todoTask).getByTestId("todo-item-toggle").click();
    }

    public Integer todoCount(){
        return Integer.valueOf(page.locator("[class='todo-count']").textContent().replace(" items left!", ""));
    }

    public void clearCompletedItems() {
        page.getByRole(BUTTON, new Page.GetByRoleOptions().setName("Clear completed")).click();
    }

    public String currentFilter() {
        return page.locator("a.selected").textContent();
    }

    public void setFilter(String filter) {
        page.getByRole(LINK, new Page.GetByRoleOptions().setName(filter)).click();
    }
}
