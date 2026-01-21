package com.carlopolancos.playwright.todomvc;

import com.carlopolancos.playwright.fixtures.ChromeHeadlessOptions;
import com.carlopolancos.playwright.fixtures.TodoMvcAppPage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.options.AriaRole.*;

@DisplayName("Filtering todo items")
@Feature("Filtering todo items")
@UsePlaywright(ChromeHeadlessOptions.class)
public class FilteringTodoItemsTest {

    TodoMvcAppPage todoMvcAppPage;

    @BeforeEach
    void openApp(Page page){
        todoMvcAppPage = new TodoMvcAppPage(page);
        todoMvcAppPage.open();
    }

    @DisplayName("All items should be displayed by default")
    @Test
    void allItemsShouldBeDisplayedByDefault(Page page) {
        todoMvcAppPage.addTodoItems("Feed the cat", "Walk the dog", "Buy some milk");
//        assertThat(page.getByRole(LINK, new Page.GetByRoleOptions().setName("All"))).hasClass("selected");
        Assertions.assertThat(todoMvcAppPage.currentFilter()).isEqualTo("All");
    }



    @DisplayName("Should be able to filter active items")
    @Test
    void shouldBeAbleToFilterActiveItems(Page page) {
        todoMvcAppPage.addTodoItems("Feed the cat", "Walk the dog", "Buy some milk");
        todoMvcAppPage.completeItem("Walk the dog");
//        page.getByRole(LINK, new Page.GetByRoleOptions().setName("Active")).click();
        todoMvcAppPage.setFilter("Active");
        Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                .containsExactly("Feed the cat", "Buy some milk");
    }

    @DisplayName("Should be able to filter completed items")
    @Test
    void shouldBeAbleToFilterCompletedItems(Page page) {
        todoMvcAppPage.addTodoItems("Feed the cat", "Walk the dog", "Buy some milk");
        todoMvcAppPage.completeItem("Walk the dog");
        todoMvcAppPage.setFilter("Completed");
        Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                .containsExactly("Walk the dog");
    }

    @DisplayName("Should be able to revert to showing all items")
    @Test
    void shouldBeAbleToRevertToShowingAllItems(Page page) {
        todoMvcAppPage.addTodoItems("Feed the cat", "Walk the dog", "Buy some milk");
        todoMvcAppPage.completeItem("Walk the dog");
        todoMvcAppPage.setFilter("Completed");
        todoMvcAppPage.setFilter("All");
        Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                .containsExactly("Feed the cat", "Walk the dog", "Buy some milk");
    }
}
