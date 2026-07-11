import {
    Box,
    List,
    ListItemButton,
    ListItemIcon,
    ListItemText
} from "@mui/material";

import { NavLink } from "react-router-dom";

import { navigationItems } from "../../constants/navigation";

function Sidebar() {

    return (

        <Box
            sx={{
                width: 240,
                borderRight: "1px solid #ddd",
                minHeight: "calc(100vh - 64px)"
            }}
        >

            <List>

                {navigationItems.map(item => {

                    const Icon = item.icon;

                    return (

                        <ListItemButton
                            key={item.path}
                            component={NavLink}
                            to={item.path}
                            sx={{
                                "&.active": {
                                    backgroundColor: "#e3f2fd"
                                }
                            }}
                        >

                            <ListItemIcon>

                                <Icon />

                            </ListItemIcon>

                            <ListItemText
                                primary={item.text}
                            />

                        </ListItemButton>

                    );

                })}

            </List>

        </Box>

    );

}

export default Sidebar;