
public class UserTest {
	@Test
    void testUserSettersAndGetters() {

        User user = new User();

        user.setId(1L);
        user.setUsername("admin");
        user.setPassword("123");

        Set<Role> roles = new HashSet<>();
        user.setRoles(roles);

        assertEquals(1L, user.getId());
        assertEquals("admin", user.getUsername());
        assertEquals("123", user.getPassword());
        assertNotNull(user.getRoles());
    }
}
