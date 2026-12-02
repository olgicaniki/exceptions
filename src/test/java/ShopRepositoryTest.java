import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShopRepositoryTest {
    //Напишите два автотеста на репозиторий: первый должен проверять успешность удаления существующего элемента,
    //второй — генерации NotFoundException при попытке удаления несуществующего элемента.

    Product product1 = new Product(1, "Хлеб", 100);
    Product product2 = new Product(2, "Курица", 200);
    Product product3 = new Product(3, "Апельсин", 300);

    @Test
    public void shouldRemoveExistingProduct() {
        ShopRepository repo = new ShopRepository();
        repo.add(product1);
        repo.add(product2);
        repo.add(product3);

        repo.removeById(product3.getId());

        Product[] expected = {product1, product2};
        Product[] actual = repo.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldThrowNotFoundException() {
        ShopRepository repo = new ShopRepository();
        repo.add(product1);
        repo.add(product2);
        repo.add(product3);

        NotFoundException exception = Assertions.assertThrows(
                NotFoundException.class,
                () -> repo.removeById(4)
        );

        Assertions.assertEquals("Element with id: 4 not found", exception.getMessage());
    }
}
