package ma.enset.springangularjwspringsecurity.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import ma.enset.springangularjwspringsecurity.dto.CurrentAccountRequestDTO;
import ma.enset.springangularjwspringsecurity.dto.TransferRequestDTO;
import ma.enset.springangularjwspringsecurity.entity.Customer;
import ma.enset.springangularjwspringsecurity.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Sql(statements = {
        "DELETE FROM account_operations",
        "DELETE FROM current_accounts",
        "DELETE FROM salary_accounts",
        "DELETE FROM bank_accounts",
        "DELETE FROM customers"
}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
class BankAccountControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private CustomerRepository customerRepository;

    @Test
    void shouldCreateCurrentAccountAndListAccounts() throws Exception {
        Customer customer = new Customer();
        customer.setName("Bob");
        customer.setEmail("bob@example.com");
        customerRepository.save(customer);

        CurrentAccountRequestDTO request = new CurrentAccountRequestDTO();
        request.setCustomerId(customer.getId());
        request.setInitialBalance(new BigDecimal("1000.00"));
        request.setOverdraft(new BigDecimal("200.00"));

        mockMvc.perform(post("/accounts/current")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.type").value("CURRENT"));

        mockMvc.perform(get("/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(1)));
    }

    @Test
    void shouldTransferBetweenAccounts() throws Exception {
        Customer customer = new Customer();
        customer.setName("Carol");
        customer.setEmail("carol@example.com");
        customerRepository.save(customer);

        CurrentAccountRequestDTO source = new CurrentAccountRequestDTO();
        source.setCustomerId(customer.getId());
        source.setInitialBalance(new BigDecimal("1000.00"));
        source.setOverdraft(new BigDecimal("100.00"));

        CurrentAccountRequestDTO target = new CurrentAccountRequestDTO();
        target.setCustomerId(customer.getId());
        target.setInitialBalance(new BigDecimal("200.00"));
        target.setOverdraft(new BigDecimal("50.00"));

        String sourceResponse = mockMvc.perform(post("/accounts/current")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(source)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        String targetResponse = mockMvc.perform(post("/accounts/current")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(target)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        var sourceAccount = objectMapper.readTree(sourceResponse);
        var targetAccount = objectMapper.readTree(targetResponse);

        TransferRequestDTO transfer = new TransferRequestDTO();
        transfer.setSourceAccountId(sourceAccount.get("id").asLong());
        transfer.setTargetAccountId(targetAccount.get("id").asLong());
        transfer.setAmount(new BigDecimal("300.00"));

        mockMvc.perform(post("/accounts/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(transfer)))
                .andExpect(status().isOk());
    }
}
