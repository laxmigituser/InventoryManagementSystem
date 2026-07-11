import DashboardIcon from "@mui/icons-material/Dashboard";
import InventoryIcon from "@mui/icons-material/Inventory2";
import CategoryIcon from "@mui/icons-material/Category";
import LocalShippingIcon from "@mui/icons-material/LocalShipping";
import PeopleIcon from "@mui/icons-material/People";
import WarehouseIcon from "@mui/icons-material/Warehouse";
import AssessmentIcon from "@mui/icons-material/Assessment";

export const navigationItems = [
    {
        text: "Dashboard",
        path: "/",
        icon: DashboardIcon
    },
    {
        text: "Products",
        path: "/products",
        icon: InventoryIcon
    },
    {
        text: "Categories",
        path: "/categories",
        icon: CategoryIcon
    },
    {
        text: "Suppliers",
        path: "/suppliers",
        icon: LocalShippingIcon
    },
    {
        text: "Customers",
        path: "/customers",
        icon: PeopleIcon
    },
    {
        text: "Inventory",
        path: "/inventory",
        icon: WarehouseIcon
    },
    {
        text: "Reports",
        path: "/reports",
        icon: AssessmentIcon
    }
];