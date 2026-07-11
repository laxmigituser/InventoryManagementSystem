import { BrowserRouter, Routes, Route } from "react-router-dom";

import MainLayout from "../layouts/MainLayout";

import DashboardPage from "../pages/dashboard/DashboardPage";
import ProductPage from "../pages/products/ProductPage";
import CategoryPage from "../pages/categories/CategoryPage";
import SupplierPage from "../pages/suppliers/SupplierPage";
import CustomerPage from "../pages/customers/CustomerPage";
import InventoryPage from "../pages/inventory/InventoryPage";
import ReportPage from "../pages/reports/ReportPage";
import LoginPage from "../pages/auth/LoginPage";

function AppRouter() {

    return (

        <BrowserRouter>

            <Routes>
<Route
    path="/login"
    element={<LoginPage />}
/>
                <Route element={<MainLayout />}>

                    <Route path="/" element={<DashboardPage />} />

                    <Route path="/products" element={<ProductPage />} />

                    <Route path="/categories" element={<CategoryPage />} />

                    <Route path="/suppliers" element={<SupplierPage />} />

                    <Route path="/customers" element={<CustomerPage />} />

                    <Route path="/inventory" element={<InventoryPage />} />

                    <Route path="/reports" element={<ReportPage />} />

                </Route>

            </Routes>

        </BrowserRouter>

    );

}

export default AppRouter;