class Node:

    def __init__(self, url):

        self.url = url

        self.prev = None

        self.next = None

class BrowserHistory:

    def __init__(self, homepage):

        self.current = Node(homepage)

    # Переход на новую страницу

    def visit(self, url):

        new_page = Node(url)

        self.current.next = None  # удаляем "будущее"

        new_page.prev = self.current

        self.current.next = new_page

        self.current = new_page

    # Назад

    def back(self):

        if self.current.prev:

            self.current = self.current.prev

        return self.current.url

    # Вперед

    def forward(self):

        if self.current.next:

            self.current = self.current.next

        return self.current.url

    # Поиск вперед

    def search_forward(self, url):

        temp = self.current

        while temp:

            if temp.url == url:

                return True

            temp = temp.next

        return False

    # Поиск назад

    def search_backward(self, url):

        temp = self.current

        while temp:

            if temp.url == url:

                return True

            temp = temp.prev

        return False

    # Удаление текущей страницы

    def delete_current(self):

        if not self.current:

            return

        if self.current.prev:

            self.current.prev.next = self.current.next

        if self.current.next:

            self.current.next.prev = self.current.prev

        # Перемещаемся

        if self.current.prev:

            self.current = self.current.prev

        else:

            self.current = self.current.next
