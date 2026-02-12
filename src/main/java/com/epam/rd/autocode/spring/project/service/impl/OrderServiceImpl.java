package com.epam.rd.autocode.spring.project.service.impl;

import com.epam.rd.autocode.spring.project.dto.BookItemDTO;
import com.epam.rd.autocode.spring.project.dto.OrderDTO;
import com.epam.rd.autocode.spring.project.exception.NotFoundException;
import com.epam.rd.autocode.spring.project.model.*;
import com.epam.rd.autocode.spring.project.repo.*;
import com.epam.rd.autocode.spring.project.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;
    private final EmployeeRepository employeeRepository;
    private final BookRepository bookRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<OrderDTO> getOrdersByClient(String clientEmail) {

        log.info("Fetching orders for client: {}",
                clientEmail);

        Client client =
                clientRepository.findByEmail(clientEmail)
                        .orElseThrow(NotFoundException::new);

        return orderRepository.findAll()
                .stream()
                .filter(order ->
                        order.getClient().getId()
                                .equals(client.getId()))
                .map(order ->
                        modelMapper.map(order, OrderDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDTO> getOrdersByEmployee(String employeeEmail) {

        log.info("Fetching orders for employee: {}",
                employeeEmail);

        Employee employee =
                employeeRepository.findByEmail(employeeEmail)
                        .orElseThrow(NotFoundException::new);

        return orderRepository.findAll()
                .stream()
                .filter(order ->
                        order.getEmployee().getId()
                                .equals(employee.getId()))
                .map(order ->
                        modelMapper.map(order, OrderDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public OrderDTO addOrder(OrderDTO orderDTO) {

        log.info("Creating order for client: {}",
                orderDTO.getClientEmail());

        Client client =
                clientRepository.findByEmail(
                                orderDTO.getClientEmail())
                        .orElseThrow(NotFoundException::new);

        Employee employee =
                employeeRepository.findByEmail(
                                orderDTO.getEmployeeEmail())
                        .orElseThrow(NotFoundException::new);

        Order order = new Order();
        order.setClient(client);
        order.setEmployee(employee);
        order.setOrderDate(orderDTO.getOrderDate());
        order.setPrice(orderDTO.getPrice());

        List<BookItem> bookItems =
                orderDTO.getBookItems()
                        .stream()
                        .map(itemDTO ->
                                createBookItem(itemDTO, order))
                        .collect(Collectors.toList());

        order.setBookItems(bookItems);

        Order saved =
                orderRepository.save(order);

        return modelMapper.map(saved, OrderDTO.class);
    }

    @Override
    public OrderDTO confirmOrder(Long orderId) {

        log.info("Confirming order id={}", orderId);

        Order order =
                orderRepository.findById(orderId)
                        .orElseThrow(NotFoundException::new);

        return modelMapper.map(order, OrderDTO.class);
    }

    private BookItem createBookItem(
            BookItemDTO itemDTO,
            Order order) {

        Book book =
                bookRepository.findByName(
                                itemDTO.getBookName())
                        .orElseThrow(NotFoundException::new);

        BookItem bookItem = new BookItem();
        bookItem.setBook(book);
        bookItem.setQuantity(itemDTO.getQuantity());
        bookItem.setOrder(order);

        return bookItem;
    }
}
