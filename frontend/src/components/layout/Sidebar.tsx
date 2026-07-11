import { Box, List, ListItemButton, ListItemText } from "@mui/material";
import { Link } from "react-router-dom";

function Sidebar() {
    return (
        <Box sx={{ width: 220 }}>

            <List>

                <ListItemButton component={Link} to="/">
                    <ListItemText primary="Dashboard" />
                </ListItemButton>

                <ListItemButton component={Link} to="/products">
                    <ListItemText primary="Products" />
                </ListItemButton>

                <ListItemButton component={Link} to="/categories">
                    <ListItemText primary="Categories" />
                </ListItemButton>

                <ListItemButton component={Link} to="/suppliers">
                    <ListItemText primary="Suppliers" />
                </ListItemButton>

                <ListItemButton component={Link} to="/customers">
                    <ListItemText primary="Customers" />
                </ListItemButton>

                <ListItemButton component={Link} to="/inventory">
                    <ListItemText primary="Inventory" />
                </ListItemButton>

                <ListItemButton component={Link} to="/reports">
                    <ListItemText primary="Reports" />
                </ListItemButton>

            </List>

        </Box>
    );
}

export default Sidebar;