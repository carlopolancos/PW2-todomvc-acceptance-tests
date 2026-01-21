package com.carlopolancos.playwright.todomvc;

import com.carlopolancos.playwright.fixtures.ChromeHeadlessOptions;
import com.carlopolancos.playwright.fixtures.TodoMvcAppPage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.UsePlaywright;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.assertj.core.api.Assertions;
import org.junit.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Adding and deleting todo items in the list")
@Feature("Adding and deleting todo items in the list")
@UsePlaywright(ChromeHeadlessOptions.class)
public class AddingAndDeletingTodoItemsTest {

    TodoMvcAppPage todoMvcAppPage;

    @BeforeEach
    void openApp(Page page){
        todoMvcAppPage = new TodoMvcAppPage(page);
        todoMvcAppPage.open();
    }

    @Story("When the application starts")
    @DisplayName("When the application starts")
    @Nested
    class WhenTheApplicationStarts {

        @DisplayName("The list should be empty")
        @Test
        void the_list_should_initially_be_empty(){
//            assertThat(page.getByTestId("todo-list")).not().isVisible();
            Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed()).isEmpty();
        }

        @DisplayName("The user should be prompted to enter a todo item")
        @Test
        void the_user_should_be_prompted_to_enter_a_todo_item() {
            assertThat(todoMvcAppPage.todoField()).isVisible();
            assertThat(todoMvcAppPage.todoField())
                    .hasAttribute("placeholder", "What needs to be done?");
        }
    }

    @Story("When we want to add items to the list")
    @DisplayName("When we want to add items to the list")
    @Nested
    class WhenAddingItems {

        @DisplayName("We can add a single item")
        @Test
        void addingASingleItem(){
            todoMvcAppPage.addTodoItem("Feed the cat");
            Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                    .containsExactly("Feed the cat");
        }

        @DisplayName("We can add multiple items")
        @Test
        void addingMultipleItems(){
            todoMvcAppPage.addTodoItem("Feed the cat");
            todoMvcAppPage.addTodoItem("Walk the dog");
            Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                    .containsExactly("Feed the cat", "Walk the dog");
        }

        @DisplayName("We cant add an empty item")
        @Test
        void addingAnEmptyItem(){
            todoMvcAppPage.addTodoItem("Feed the cat");
            todoMvcAppPage.addTodoItem("");
            Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                    .containsExactly("Feed the cat");
        }

        @DisplayName("We can add duplicate items")
        @Test
        void addingDuplicateItems(){
            todoMvcAppPage.addTodoItems("Feed the cat", "Walk the dog", "Feed the cat");
            Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                    .containsExactly("Feed the cat", "Walk the dog", "Feed the cat");
        }

//        @DisplayName("We can add items with non-English characters")
//        @Test
//        void addNonEnglishItems(){
//            todoMvcAppPage.addTodoItems("Feed the cat", "犬の散歩をする", "إطعام القطة");
//            Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed()).containsExactly("Feed the cat", "犬の散歩をする", "إطعام القطة");
//        }

        @DisplayName("We can add items with non-English characters")
        @ParameterizedTest
        @CsvSource({
                "Feed the cat",             // English
                "Alimentar al gato",        // Spanish
                "להאכיל את החתול",          // Hebrew
                "ให้อาหารแมว",                // Thai
                "喂猫",                      // Chinese
                "إطعام القطة",              // Arabic
                "кормить кошку",            // Russian
                "猫に餌をやる",               // Japanese
                "고양이에게 먹이를 주다"       // Korean
        })
        void addNonEnglishItems(String todoTask) {
            todoMvcAppPage.addTodoItem(todoTask);
            Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                    .containsExactly(todoTask);
        }
    }

    @Story("When we want to delete item in list")
    @DisplayName("When we want to delete item in list")
    @Nested
    class WhenDeletingItems {

        @BeforeEach
        void addAllItems() {
            todoMvcAppPage.addTodoItems("Feed the cat", "Walk the dog", "Buy some milk");
        }

        @DisplayName("We can delete an item in the middle of the list")
        @Test
        void deletingAnItemInTheMiddleOfTheList () {
            todoMvcAppPage.deleteItem("Walk the dog");
            Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                    .containsExactly("Feed the cat", "Buy some milk");
        }

        @DisplayName("We can delete an item at the end of the list")
        @Test
        void deletingAnItemAtTheEndOfTheList () {
            todoMvcAppPage.deleteItem("Buy some milk");
            Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                    .containsExactly("Feed the cat", "Walk the dog");
        }

        @DisplayName("We can delete an item at the start of the list")
        @Test
        void deletingAnItemAtTheStartOfTheList () {
            todoMvcAppPage.deleteItem("Feed the cat");
            Assertions.assertThat(todoMvcAppPage.todoItemsDisplayed())
                    .containsExactly( "Walk the dog", "Buy some milk");
        }
    }
}
