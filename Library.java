import java.io.IOException;
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Publication {
    private String title;
    private String author;
    private int year;
    private String galuz;
    private String category;
    private boolean isReserved;
    private String language;
    private int pages;
    private String ageRecommendation;
    private String supplyPeriod;
    public Publication(String title, String author, int year, String galuz, String category, String language, int pages, String ageRecommendation, String supplyPeriod) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.galuz = galuz;
        this.category = category;
        this.isReserved = false;
        this.language = language;
        this.pages = pages;
        this.ageRecommendation = ageRecommendation;
        this.supplyPeriod = supplyPeriod;
    }


    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public String getCategory() {
        return category;
    }

    public String getGaluz() {
        return galuz;
    }

    public boolean isReserved() {
        return isReserved;
    }

    public void reserve() {
        isReserved = true;
    }
    public String getLanguage() {
        return language;
    }

    public int getPages() {
        return pages;
    }

    public String getAgeRecommendation() {
        return ageRecommendation;
    }

    public String getSupplyPeriod() {
        return supplyPeriod;
    }

    @Override
    public String toString() {
        String reservationStatus = isReserved ? " (ЗАБРОНЬОВАНО)" : "";
        return String.format("%-25s%-20s%-15s%-20s%-20s%-15s%-10s%-10s%-10s%s",
                title, author, year, category, galuz, language, pages, ageRecommendation, supplyPeriod, reservationStatus);
    }
}

public class Library {
    private Map<String, List<Publication>> categoryPublications = new HashMap<>();
    private Map<Publication, Boolean> reservations = new HashMap<>();
    private static final String FILENAME = "library.txt";

    public Library() {
        addPublication("Книги", "Темні_матерії", "Пулман", 2020, "Фантастика", "Українська", 300, "16+", "Щомісячно");
        addPublication("Журнали", "Forbes_Ukraine", "Форбс", 2023, "Інтерв'ю", "Українська", 50, "18+", "Щотижня");
        addPublication("Справочники", "Граматика", "Голіцинський", 2022, "Англійська_мова", "Англійська", 150, "14+", "Раз на рік");
        addPublication("Атласи", "Географія", "ІПТ", 2019, "11_клас", "Українська", 50, "12+", "Раз на рік");
        addPublication("Автореферати", "Мистецтвознавство", "Невідомо", 2021, "Культура_мистецтво", "Українська", 75, "16+", "Раз на 3 місяця");
        addPublication("Газети", "Газета_по-українські", "Запорожченко", 2023, "Новини", "Українська", 20, "16+", "Щоденно");
        addPublication("Книги", "Гарри Поттер", "Роулінг", 2000, "Фентезі", "Українська", 400, "12+", "Щомісячно");
        addPublication("Журнали", "Vogue_Ukraine", "Vogue", 2023, "Мода", "Українська", 100, "18+", "Щотижня");
        addPublication("Справочники", "Іноземні слова", "Даль", 1864, "Англійська_мова", "Англійська", 5000, "14+", "Раз на 5 років");
        addPublication("Атласи", "Історія_України", "ІПТ", 2020, "11_клас", "Українська", 50, "12+", "Раз на рік");
        addPublication("Автореферати", "Історія_України", "Невідомо", 2021, "історія", "Українська", 75, "16+", "Раз на 3 місяця");
        addPublication("Газети", "Суспільне", "Мовник", 2023, "Новини", "Українська", 25, "14+", "Щоденно");

    }


    public void addPublication(String category, String title, String author, int year, String galuz, String language, int pages, String ageRecommendation, String supplyPeriod) {
        Publication publication = new Publication(title, author, year, galuz, category, language, pages, ageRecommendation, supplyPeriod);
        categoryPublications.computeIfAbsent(category, k -> new ArrayList<>()).add(publication);
        reservations.put(publication, false);
    }

    public void removePublication(Publication publication) {
        for (List<Publication> publicationsInCategory : categoryPublications.values()) {
            publicationsInCategory.removeIf(p -> p.equals(publication));
        }
    }

    public void displayPublications() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Список видань:");
        System.out.println("1. Вивести увесь список видань");
        System.out.println("2. Вивести тільки книги");
        System.out.println("3. Вивести тільки журнали");
        System.out.println("4. Вивести тільки автореферати");
        System.out.println("5. Вивести тільки газети");
        System.out.println("6. Вивести тільки справочники");
        System.out.println("7. Вивести тільки атласи");
        System.out.println("8. Вивести тільки енциклопедії");
        System.out.println("9. Вивести тільки біблії");
        System.out.println("10. Вивести тільки фотографії");
        System.out.println("11. Вивести тільки кулінарію");
        System.out.println("12. Вивести тільки спортивні видання");
        System.out.println("13. Вивести тільки медичні публікації");
        System.out.println("14. Назад");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                displayAllPublications();
                break;
            case 2:
                displayPublicationsByCategory("Книги");
                break;
            case 3:
                displayPublicationsByCategory("Журнали");
                break;
            case 4:
                displayPublicationsByCategory("Автореферати");
                break;
            case 5:
                displayPublicationsByCategory("Газети");
                break;
            case 6:
                displayPublicationsByCategory("Справочники");
                break;
            case 7:
                displayPublicationsByCategory("Атласи");
                break;
            case 8:
                displayPublicationsByCategory("Енциклопедії");
                break;
            case 9:
                displayPublicationsByCategory("Біблії");
                break;
            case 10:
                displayPublicationsByCategory("Фотографії");
                break;
            case 11:
                displayPublicationsByCategory("Кулінарія");
                break;
            case 12:
                displayPublicationsByCategory("Спортивні видання");
                break;
            case 13:
                displayPublicationsByCategory("Медичні публікації");
                break;
            case 14:
                break;
            default:
                System.out.println("Невірний вибір.");
                break;
        }
    }

    private void displayAllPublications() {
        System.out.println("Список видань:");
        System.out.printf("%-25s%-20s%-15s%-20s%-20s%-15s%-10s%-10s%s\n", "Назва:", "Автор", "Рік видання", "Категорія", "Вид галузі", "Мова", "Сторінки", "Вік", "Період");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------");
        for (List<Publication> publicationsInCategory : categoryPublications.values()) {
            for (Publication publication : publicationsInCategory) {
                System.out.println(publication);
            }
        }
    }

    private void displayPublicationsByCategory(String category) {
        System.out.println("Виведення видань категорії '" + category + "':");
        System.out.printf("%-25s%-20s%-15s%-20s%-20s%-15s%-10s%-10s%s\n", "Назва:", "Автор", "Рік видання", "Категорія", "Вид галузі", "Мова", "Сторінки", "Вік", "Період");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------");
        List<Publication> publicationsInCategory = categoryPublications.get(category);
        if (publicationsInCategory != null) {
            for (Publication publication : publicationsInCategory) {
                System.out.println(publication);
            }
        } else {
            System.out.println("Немає видань у цій категорії.");
        }
    }


    public void reservePublication(Publication publication) {
        if (reservations.containsKey(publication)) {
            publication.reserve();
            System.out.println("Видання заброньовано: " + publication.getTitle());
        } else {
            System.out.println("Видання не знайдено.");
        }
    }

    public void movePublicationToCategory(Publication publication, String newCategory) {
        String currentCategory = publication.getCategory();
        if (!currentCategory.equals(newCategory)) {
            removePublication(publication);
            addPublication(newCategory, publication.getTitle(), publication.getAuthor(), publication.getYear(), publication.getGaluz(),
                    publication.getLanguage(), publication.getPages(), publication.getAgeRecommendation(), publication.getSupplyPeriod());
            System.out.println("Видання переміщено до категорії: " + newCategory);
        } else {
            System.out.println("Видання вже знаходиться в даній категорії.");
        }
    }

    public void findPublicationByMenu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Виберіть параметр пошуку:");
        System.out.println("1. За назвою");
        System.out.println("2. За автором");
        System.out.println("3. За роком");
        System.out.println("4. За видом галузі");
        System.out.println("5. Назад");

        int searchChoice = scanner.nextInt();
        switch (searchChoice) {
            case 1:
                System.out.println("Введіть назву видання для пошуку:");
                String titleToFind = scanner.next();
                findPublication(titleToFind);
                break;
            case 2:
                System.out.println("Введіть ім'я автора для пошуку:");
                String authorToFind = scanner.next();
                findPublicationByAuthor(authorToFind);
                break;
            case 3:
                System.out.println("Введіть рік видання для пошуку:");
                int yearToFind = scanner.nextInt();
                findPublicationByYear(yearToFind);
                break;
            case 4:
                System.out.println("Введіть вид галузі для пошуку:");
                String galuzToFind = scanner.next();
                findPublicationByGaluz(galuzToFind);
                break;
            case 5:
                // Назад
                break;
            default:
                System.out.println("Невірний вибір.");
                break;
        }
    }

    // Додано нові методи пошуку у клас Library
    public void findPublicationByAuthor(String authorToFind) {
        boolean found = false;

        for (List<Publication> publicationsInCategory : categoryPublications.values()) {
            for (Publication publication : publicationsInCategory) {
                if (publication.getAuthor().equals(authorToFind)) {
                    found = true;
                    System.out.println("Знайдено видання:");
                    System.out.printf("%-25s%-20s%-15s%-20s%-20s%-15s%-10s%-10s%s\n", "Назва:", "Автор", "Рік видання", "Категорія", "Вид галузі", "Мова", "Сторінки", "Вік", "Період");
                    System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------");
                    System.out.println(publication);
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Видання не знайдено.");
        }
    }

    public void findPublicationByYear(int yearToFind) {
        boolean found = false;

        for (List<Publication> publicationsInCategory : categoryPublications.values()) {
            for (Publication publication : publicationsInCategory) {
                if (publication.getYear() == yearToFind) {
                    found = true;
                    System.out.println("Знайдено видання:");
                    System.out.printf("%-25s%-20s%-15s%-20s%-20s%-15s%-10s%-10s%s\n", "Назва:", "Автор", "Рік видання", "Категорія", "Вид галузі", "Мова", "Сторінки", "Вік", "Період");
                    System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------");
                    System.out.println(publication);
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Видання не знайдено.");
        }
    }

    public void findPublicationByGaluz(String galuzToFind) {
        boolean found = false;

        for (List<Publication> publicationsInCategory : categoryPublications.values()) {
            for (Publication publication : publicationsInCategory) {
                if (publication.getGaluz().equals(galuzToFind)) {
                    found = true;
                    System.out.println("Знайдено видання:");
                    System.out.printf("%-25s%-20s%-15s%-20s%-20s%-15s%-10s%-10s%s\n", "Назва:", "Автор", "Рік видання", "Категорія", "Вид галузі", "Мова", "Сторінки", "Вік", "Період");
                    System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------");
                    System.out.println(publication);
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Видання не знайдено.");
        }
    }
    public void findPublication(String titleToFind) {
        boolean found = false;

        for (List<Publication> publicationsInCategory : categoryPublications.values()) {
            for (Publication publication : publicationsInCategory) {
                if (publication.getTitle().equals(titleToFind)) {
                    found = true;
                    System.out.println("Знайдено видання:");
                    System.out.printf("%-25s%-20s%-15s%-20s%-20s%-15s%-10s%-10s%s\n", "Назва:", "Автор", "Рік видання", "Категорія", "Вид галузі", "Мова", "Сторінки", "Вік", "Період");
                    System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------");
                    System.out.println(publication);
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Видання не знайдено.");
        }
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILENAME))) {
            for (Map.Entry<String, List<Publication>> entry : categoryPublications.entrySet()) {
                String category = entry.getKey();
                List<Publication> publications = entry.getValue();

                for (Publication publication : publications) {
                    writer.println(category + "," + publication.getTitle() + "," + publication.getAuthor() + ","
                            + publication.getYear() + "," + publication.getGaluz() + "," + publication.getLanguage() + ","
                            + publication.getPages() + "," + publication.getAgeRecommendation() + ","
                            + publication.getSupplyPeriod());
                }
            }

            System.out.println("Дані збережено у файл.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILENAME))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 9);
                if (parts.length == 9) {
                    String category = parts[0];
                    String title = parts[1];
                    String author = parts[2];
                    int year = Integer.parseInt(parts[3]);
                    String galuz = parts[4];
                    String language = parts[5];
                    int pages = Integer.parseInt(parts[6]);
                    String ageRecommendation = parts[7];
                    String supplyPeriod = parts[8];

                    addPublication(category, title, author, year, galuz, language, pages, ageRecommendation, supplyPeriod);
                }
            }

            System.out.println("Дані завантажено з файлу.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Меню:");
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------");
            System.out.println("1. Додати нове видання");
            System.out.println("2. Видалити видання");
            System.out.println("3. Вивести список видань");
            System.out.println("4. Забронювати видання");
            System.out.println("5. Перенести видання в іншу категорію");
            System.out.println("6. Знайти видання");
            System.out.println("7. Зберегти у файл");
            System.out.println("8. Зчитування з файлу");
            System.out.println("9. Вихід");
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------------------------");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Виберіть категорію видання:");
                    System.out.println("1. Книги");
                    System.out.println("2. Журнали");
                    System.out.println("3. Автореферати");
                    System.out.println("4. Газети");
                    System.out.println("5. Справочники");
                    System.out.println("6. Атласи");
                    System.out.println("7. Енциклопедії");
                    System.out.println("8. Біблії");
                    System.out.println("9. Фотографії");
                    System.out.println("10. Кулінарія");
                    System.out.println("11. Спортивні видання");
                    System.out.println("12. Медичні публікації");
                    int categoryChoice = scanner.nextInt();
                    String category = "";
                    switch (categoryChoice) {
                        case 1:
                            category = "Книги";
                            break;
                        case 2:
                            category = "Журнали";
                            break;
                        case 3:
                            category = "Автореферати";
                            break;
                        case 4:
                            category = "Газети";
                            break;
                        case 5:
                            category = "Справочники";
                            break;
                        case 6:
                            category = "Атласи";
                            break;
                        case 7:
                            category = "Енциклопедії";
                            break;
                        case 8:
                            category = "Біблії";
                            break;
                        case 9:
                            category = "Фотографії";
                            break;
                        case 10:
                            category = "Кулінарія";
                            break;
                        case 11:
                            category = "Спортивні видання";
                            break;
                        case 12:
                            category = "Медичні публікації";
                            break;
                        default:
                            System.out.println("Невірний вибір категорії.");
                            break;
                    }

                    if (!category.isEmpty()) {
                        System.out.print("Назва: ");
                        String title = scanner.next();
                        System.out.print("Автор: ");
                        String author = scanner.next();
                        System.out.print("Рік видання: ");
                        int year = scanner.nextInt();
                        System.out.print("Вид галузі: ");
                        String galuz = scanner.next();
                        System.out.print("Мова видання: ");
                        String language = scanner.next();
                        System.out.print("Кількість сторінок: ");
                        int pages = scanner.nextInt();
                        System.out.print("Рекомендації за віком: ");
                        String ageRecommendation = scanner.next();
                        System.out.print("Період постачання: ");
                        String supplyPeriod = scanner.next();

                        library.addPublication(category, title, author, year, galuz, language, pages, ageRecommendation, supplyPeriod);
                        System.out.println("Видання додано до бібліотеки.");
                    }
                    break;
                case 2:
                    System.out.println("Введіть назву видання для видалення:");
                    String titleToRemove = scanner.next();
                    for (List<Publication> publicationsInCategory : library.categoryPublications.values()) {
                        for (Publication publication : publicationsInCategory) {
                            if (publication.getTitle().equals(titleToRemove)) {
                                library.removePublication(publication);
                                System.out.println("Видання видалено з бібліотеки.");
                                break;
                            }
                        }
                    }
                    break;
                case 3:
                    library.displayPublications();
                    break;
                case 4:
                    System.out.println("Введіть назву видання для бронювання:");
                    String titleToReserve = scanner.next();
                    for (List<Publication> publicationsInCategory : library.categoryPublications.values()) {
                        for (Publication publication : publicationsInCategory) {
                            if (publication.getTitle().equals(titleToReserve)) {
                                library.reservePublication(publication);
                                break;
                            }
                        }
                    }
                    break;
                case 5:
                    System.out.println("Введіть назву видання та нову категорію для перенесення:");
                    String titleToMove = scanner.next();
                    String newCategory = scanner.next();
                    for (List<Publication> publicationsInCategory : library.categoryPublications.values()) {
                        for (Publication publication : publicationsInCategory) {
                            if (publication.getTitle().equals(titleToMove)) {
                                library.movePublicationToCategory(publication, newCategory);
                                break;
                            }
                        }
                    }
                    break;
                case 6:
                    library.findPublicationByMenu();
                    break;
                case 7:
                    library.saveToFile();
                    break;
                case 8:
                    library.loadFromFile();
                    break;
                case 9:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Такого вибору немає");
            }
        }
    }
}
