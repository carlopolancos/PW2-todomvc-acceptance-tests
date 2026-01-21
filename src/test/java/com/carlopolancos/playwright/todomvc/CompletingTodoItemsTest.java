package com.carlopolancos.playwright.todomvc;

import com.carlopolancos.playwright.fixtures.ChromeHeadlessOptions;
import com.carlopolancos.playwright.fixtures.TodoMvcAppPage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Feature;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Completing todo items in the list")
@Feature("Completing todo items in the list")
@UsePlaywright(ChromeHeadlessOptions.class)
public class CompletingTodoItemsTest {

    TodoMvcAppPage todoMvcAppPage;

    @BeforeEach
    void openApp(Page page){
        todoMvcAppPage = new TodoMvcAppPage(page);
        todoMvcAppPage.open();
        todoMvcAppPage.addTodoItems("Feed the cat", "Walk the dog", "Buy some milk");
    }

    @DisplayName("Completed items should be marked as completed")
    @Test
    void completedItemsShouldBeMarkedAsCompleted(Page page) {
        todoMvcAppPage.completeItem("Feed the cat");
        assertThat(todoMvcAppPage.todoRow("Feed the cat")).hasClass("completed");
    }

    @DisplayName("Completing an item should update the number of items left count")
    @Test
    void completingAnItemShouldUpdateTheNumberOfItemsLeftCount() {
        todoMvcAppPage.completeItem("Feed the cat");
        assertEquals(2, todoMvcAppPage.todoCount());
    }

    @DisplayName("Should be able to clear completed items")
    @Test
    void shouldBeAbleToClearCompletedItems() {
        todoMvcAppPage.completeItem("Walk the dog");
        todoMvcAppPage.clearCompletedItems();
        Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                .containsExactly("Feed the cat", "Buy some milk");
    }
}
